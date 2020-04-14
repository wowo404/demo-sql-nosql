package org.liu.demo.cache;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class LettuceTest {

    private RedisClient redisClient;
    private StatefulRedisConnection<String, String> connection;
    private RedisCommands<String, String> commands;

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
        commands = connection.sync();
    }

    @After
    public void destroy(){
        connection.close();
        redisClient.shutdown();
    }

    @Test
    public void ping(){
        String ping = commands.ping();
        System.out.println(ping);
    }

    @Test
    public void save(){
        String result = commands.set("my-test-1", "Hello World");
        System.out.println(result);
    }

    @Test
    public void update(){
        String result = commands.set("my-test-1", "Hello World");
        System.out.println(result);
    }

    @Test
    public void delete(){
        Long result = commands.del("my-test-1");
        //1：表示删除成功，0：表示删除失败
        System.out.println(result);
    }

    @Test
    public void get(){
        String result = commands.get("my-test-1");
        System.out.println(result);
    }

    @Test
    public void exists(){
        Long exists = commands.exists("my-test-1");
        //1：表示存在，0：表示不存在
        System.out.println(exists);
    }

}
