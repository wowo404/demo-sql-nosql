package org.liu.demo.cache;

import com.alibaba.fastjson.JSON;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisFuture;
import io.lettuce.core.api.StatefulRedisConnection;
import org.demo.cache.pojo.Student;
import org.demo.cache.pojo.Teacher;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class LettuceTest {

    private RedisClient redisClient;
    private StatefulRedisConnection<String, String> connection;

    @Before
    public void init(){
        //redis各种模式下的连接方式demo
        //https://github.com/lettuce-io/lettuce-core/tree/5.2.2.RELEASE/src/test/java/io/lettuce/examples
        redisClient = RedisClient.create("redis://e41cb7be6c52@192.168.17.230:6379/0");
        connection = redisClient.connect();
    }

    @After
    public void destroy(){
        connection.close();
        redisClient.shutdown();
    }

    @Test
    public void ping(){
        String ping = connection.sync().ping();
        System.out.println(ping);
    }

    @Test
    public void save(){
        String result = connection.sync().set("my-test-1", "Hello World");
        System.out.println(result);
    }

    @Test
    public void update(){
        String result = connection.sync().set("my-test-1", "Hello World");
        System.out.println(result);
    }

    @Test
    public void delete(){
        Long result = connection.sync().del("my-test-1");
        //1：表示删除成功，0：表示删除失败
        System.out.println(result);
    }

    @Test
    public void get(){
        String result = connection.sync().get("my-test-1");
        System.out.println(result);
    }

    @Test
    public void exists(){
        Long exists = connection.sync().exists("my-test-1");
        //1：表示存在，0：表示不存在
        System.out.println(exists);
    }

    @Test
    public void asyncSave() throws InterruptedException, ExecutionException, TimeoutException {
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
        RedisFuture<String> set = connection.async().set("first-object-1", json);
        String result = set.get(20, TimeUnit.SECONDS);
        System.out.println(result);
    }

}
