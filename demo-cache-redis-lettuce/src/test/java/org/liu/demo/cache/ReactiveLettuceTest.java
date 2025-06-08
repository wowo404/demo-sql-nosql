package org.liu.demo.cache;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.reactive.RedisStringReactiveCommands;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.function.Consumer;

public class ReactiveLettuceTest {

    private RedisClient client;
    private RedisStringReactiveCommands<String, String> commands;

    @Before
    public void init(){
        String uri = "";
        String property = System.getProperty("user.name");
        if ("liuzhsh".equals(property)) {
            uri = "redis://hello-_-1+1=2-_-BABY@47.99.217.240:6379/0";
        } else {
            uri = "redis://e41cb7be6c52@192.168.17.230:6379/0";
        }
        client = RedisClient.create(uri);
        commands = client.connect().reactive();
    }

    @After
    public void destroy(){
        client.shutdown();
    }

    @Test
    public void get(){
        commands.get("key-0").subscribe(new Consumer<String>() {

            public void accept(String value) {
                System.out.println(value);
            }
        });
    }

}
