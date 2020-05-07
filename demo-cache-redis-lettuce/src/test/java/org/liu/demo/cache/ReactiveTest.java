package org.liu.demo.cache;

import org.junit.Test;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.publisher.Flux;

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

            }

            public void onComplete() {
                System.out.println("Completed");
            }
        });
    }

}
