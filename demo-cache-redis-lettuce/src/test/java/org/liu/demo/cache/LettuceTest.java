package org.liu.demo.cache;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class LettuceTest {

    private RedisClient redisClient;
    private StatefulRedisConnection<String, String> connection;

    @Before
    public void init(){
        redisClient = RedisClient.create("redis://192.168.17.230:6379/0");
        connection = redisClient.connect();
        connection.async().auth("e41cb7be6c52");
    }

    @After
    public void destroy(){
        connection.close();
        redisClient.shutdown();
    }

    @Test
    public void save(){
        connection.sync().set("my-test-1", "Hello World");
    }

    @Test
    public void update(){
        connection.sync().set("my-test-1", "Hello World");
    }

    @Test
    public void delete(){
        connection.sync().del("my-test-1");
    }

    @Test
    public void get(){
        connection.sync().get("my-test-1");
    }

    @Test
    public void exists(){
        connection.sync().exists("my-test-1");
    }
}
