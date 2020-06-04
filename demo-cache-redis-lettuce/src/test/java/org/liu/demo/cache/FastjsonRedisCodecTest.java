package org.liu.demo.cache;

import com.alibaba.fastjson.JSONObject;
import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import org.demo.cache.codec.FastjsonRedisCodec;
import org.demo.cache.pojo.Student;
import org.demo.cache.pojo.Teacher;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.*;

public class FastjsonRedisCodecTest {

    private RedisClient redisClient;
    private StatefulRedisConnection<String, Object> connection;
    private RedisCommands<String, Object> commands;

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
        connection = redisClient.connect(new FastjsonRedisCodec());
        commands = connection.sync();
    }

    @After
    public void destroy (){
        connection.close();
        redisClient.shutdown();
    }

    @Test
    public void saveObject(){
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

        String result = commands.set("fastjson-test-2", student);
        System.out.println(result);
    }

    @Test
    public void get(){
        //如果在Object转json时不设置WriteClassName，则json信息中是没有class信息，fastjson只能转成jsonObject
        //如果是jackson，则转成LinkedHashMap
        JSONObject jsonObject = (JSONObject) commands.get("fastjson-test-1");
        Student student = jsonObject.toJavaObject(Student.class);
        System.out.println(student);

        Student student1 = (Student) commands.get("fastjson-test-2");
        System.out.println(student1);
    }

    @Test
    public void testSet(){
        commands.sadd("my-set-2", 1L, 2L, 3L);
        Set<Object> smembers = commands.smembers("my-set-2");
        System.out.println(smembers);
    }

}
