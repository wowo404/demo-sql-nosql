package org.liu.demo.cache;

import com.alibaba.fastjson.JSON;
import io.lettuce.core.LettuceFutures;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisFuture;
import io.lettuce.core.SetArgs;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.async.RedisAsyncCommands;
import org.demo.cache.pojo.Student;
import org.demo.cache.pojo.Teacher;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

public class LettuceAsyncTest {

    private RedisClient redisClient;
    private StatefulRedisConnection<String, String> connection;
    private RedisAsyncCommands<String, String> commands;

    @Before
    public void init(){
        String uri = "";
        String property = System.getProperty("user.name");
        if ("liuzhsh".equals(property)) {
            uri = "redis://hello-_-1+1=2-_-BABY@47.99.217.240:6379/0";
        } else {
            uri = "redis://e41cb7be6c52@192.168.17.230:6379/0";
        }
        //redis各种模式下的连接方式demo
        //https://github.com/lettuce-io/lettuce-core/tree/5.2.2.RELEASE/src/test/java/io/lettuce/examples
        redisClient = RedisClient.create(uri);
        connection = redisClient.connect();
        commands = connection.async();
    }

    @After
    public void destroy(){
//        connection.close();
//        redisClient.shutdown();
    }

    @Test
    public void testAsyncPing() throws Exception {
        RedisFuture<String> redisFuture = commands.ping();
        System.out.println("Ping result:" + redisFuture.get());
    }

    @Test
    public void save() throws InterruptedException, ExecutionException, TimeoutException {
        List<Student.CourseAndScoreInfo> courseAndScoreInfoList = new ArrayList<>();
        Student.CourseAndScoreInfo courseAndScoreInfo1 = new Student.CourseAndScoreInfo();
        courseAndScoreInfo1.setName("英语");
        courseAndScoreInfo1.setScore(98.50);

        Student.CourseAndScoreInfo courseAndScoreInfo2 = new Student.CourseAndScoreInfo();
        courseAndScoreInfo2.setName("Math");
        courseAndScoreInfo2.setScore(110.99);

        courseAndScoreInfoList.add(courseAndScoreInfo1);
        courseAndScoreInfoList.add(courseAndScoreInfo2);

        Map<String, Teacher> teacherMap = new HashMap<>();

        Teacher teacher1 = new Teacher();
        teacher1.setId(1L);
        teacher1.setName("zhang");
        teacher1.setCourse("98.63");

        teacherMap.put("zhang", teacher1);

        Student student = new Student();
        student.setId(1L);
        student.setName("断水流大师兄");
        student.setBirthday(new Date());
        student.setInSchool(false);
        student.setTotalScore(235.55);
        student.setOtherInfo(new byte[]{0x00, 0x01, 0x02});
        student.setCourseAndScoreInfoList(courseAndScoreInfoList);
        student.setTeacherMap(teacherMap);

        String json = JSON.toJSONString(student);
        RedisFuture<String> set = commands.set("first-object-1", json);
        String result = set.get(20, TimeUnit.SECONDS);
        System.out.println(result);
    }

    @Test
    public void get() throws ExecutionException, InterruptedException, TimeoutException {
        RedisFuture<String> future = commands.get("first-object-1");
        System.out.println(future.get(1, TimeUnit.MINUTES));//pull style
    }

    @Test
    public void getWithPush(){
        RedisFuture<String> future = commands.get("first-object-1");
        //push style
        future.thenAccept(new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println(value);
            }
        });
        //future.thenAccept(System.out::println);
    }

    @Test
    public void getAndAcceptAsync(){
        Executor sharedExecutor = Executors.newSingleThreadExecutor();
        RedisFuture<String> future = commands.get("snow_flake_data_center_id_");

        future.thenAcceptAsync(new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println(value);
            }
        }, sharedExecutor);

        System.out.println(future.isDone());
    }

    @Test
    public void setMultipleKeys(){
        List<RedisFuture<String>> futures = new ArrayList<RedisFuture<String>>();

        for (int i = 0; i < 10; i++) {
            futures.add(commands.set("key-" + i, "value-" + i));
        }

        LettuceFutures.awaitAll(1, TimeUnit.MINUTES, futures.toArray(new RedisFuture[futures.size()]));
    }

    @Test
    public void await() throws InterruptedException {
        RedisFuture<String> future = commands.get("key-1");

        if(!future.await(1, TimeUnit.MINUTES)) {
            System.out.println("Could not complete within the timeout");
        }
    }

    @Test
    public void futureChaining(){
        RedisFuture<String> future = commands.get("key-1");
        future.thenApply(new Function<String, Integer>() {
            @Override
            public Integer apply(String value) {
                return value.length();
            }
        }).thenAccept(new Consumer<Integer>() {
            @Override
            public void accept(Integer integer) {
                System.out.println("Got value: " + integer);
            }
        });
        //future.thenApply(String::length)
        //    .thenAccept(integer -> System.out.println("Got value: " + integer));
    }

    @Test
    public void withErrorHandler(){
        RedisFuture<String> future = commands.get("first-object-1");
        future.handle(new BiFunction<String, Throwable, String>() {
            @Override
            public String apply(String value, Throwable throwable) {
                if(throwable != null) {
                    throwable.printStackTrace();
                    return "default value";
                }
                return value;
            }
        }).thenAccept(new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println("Got value: " + value);
            }
        }).thenRun(() -> System.out.println("--"));
    }

    @Test
    public void withExceptionally(){
        RedisFuture<String> future = commands.get("first-object-1");
        future.exceptionally(new Function<Throwable, String>() {
            @Override
            public String apply(Throwable throwable) {
                if (throwable instanceof IllegalStateException) {
                    return "default value";
                }

                return "other default value";
            }
        });
    }

    @Test
    public void testAsyncSetAndGet2() throws Exception {
        SetArgs setArgs = SetArgs.Builder.nx().ex(5);
        CompletableFuture<Void> result =
                (CompletableFuture<Void>) commands.set("name", "throwable", setArgs)
                        .thenAcceptBoth(commands.get("name"),
                                (s, g) -> {
                                    System.out.println("Set命令返回:" + s);
                                    System.out.println("Get命令返回:" + g);
                                });
        result.get();
    }

}
