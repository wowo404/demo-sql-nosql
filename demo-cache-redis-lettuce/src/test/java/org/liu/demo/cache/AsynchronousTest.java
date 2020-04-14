package org.liu.demo.cache;

import org.junit.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

public class AsynchronousTest {

    @Test
    public void future() throws ExecutionException, InterruptedException {
        CompletableFuture<String> future = new CompletableFuture<>();
        System.out.println("current state:" + future.isDone());

        future.complete("my value");

        System.out.println("Current state: " + future.isDone());
        System.out.println("Got value: " + future.get());
    }

    @Test
    public void future2(){
        final CompletableFuture<String> future = new CompletableFuture<>();

        future.thenRun(() -> {
            try {
                System.out.println("Got value: " + future.get());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        System.out.println("Current state: " + future.isDone());
        future.complete("my value");
        System.out.println("Current state: " + future.isDone());
    }

    @Test
    public void futureWithCompletionStage(){
        CompletableFuture<String> future = new CompletableFuture<>();

        future.thenAccept(new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println("Got value: " + value);
            }
        });

        System.out.println("Current state: " + future.isDone());
        future.complete("my value");
        System.out.println("Current state: " + future.isDone());
    }

}
