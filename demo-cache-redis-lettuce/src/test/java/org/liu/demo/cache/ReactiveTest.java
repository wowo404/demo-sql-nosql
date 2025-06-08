package org.liu.demo.cache;

import org.junit.Test;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.function.Consumer;

public class ReactiveTest {

    @Test
    public void subscribe(){
        Flux.just("Ben", "Michael", "Mark").subscribe(new Subscriber<String>() {
            public void onSubscribe(Subscription s) {
                s.request(3);
            }

            public void onNext(String s) {
                System.out.println("Hello " + s + "!");
            }

            public void onError(Throwable t) {
                System.out.println("onError: " + t);
            }

            public void onComplete() {
                System.out.println("Completed");
            }
        });
    }

    @Test
    public void subscribe_simple(){
        Flux.just("Ben", "Michael", "Mark").doOnNext(new Consumer<String>() {
            public void accept(String s) {
                System.out.println("Hello " + s + "!");
            }
        }).doOnComplete(new Runnable() {
            public void run() {
                System.out.println("Completed");
            }
        }).subscribe();
        //Flux.just("Ben", "Michael", "Mark")
        //        .doOnNext(s -> System.out.println("Hello " + s + "!"))
        //        .doOnComplete(() -> System.out.println("Completed"))
        //        .subscribe();
    }

    @Test
    public void subscribe_control(){
        Flux.just("Ben", "Michael", "Mark") //
                .doOnNext(s -> System.out.println("Hello " + s + "!"))
                .doOnComplete(() -> System.out.println("Completed"))
                .take(2)
                .subscribe();
    }

    @Test
    public void block(){
        String last = Flux.just("Ben", "Michael", "Mark").last().block();
        System.out.println(last);

        List<String> list = Flux.just("Ben", "Michael", "Mark").collectList().block();
        System.out.println(list);
    }

}
