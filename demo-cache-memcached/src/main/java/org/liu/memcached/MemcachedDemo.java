package org.liu.memcached;

import net.rubyeye.xmemcached.CASOperation;
import net.rubyeye.xmemcached.GetsResponse;
import net.rubyeye.xmemcached.KeyIterator;
import net.rubyeye.xmemcached.MemcachedClient;
import net.rubyeye.xmemcached.exception.MemcachedException;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.*;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeoutException;

public class MemcachedDemo {

    public static void main(String[] args) throws InterruptedException, MemcachedException, TimeoutException, IOException, BrokenBarrierException {
//        add();
        set();
        get();
        CyclicBarrier barrier = new CyclicBarrier(10);
        for (int i = 0; i < 10; i++) {
            new Thread(() -> {
                try {
                    barrier.await();
                    cas();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (MemcachedException e) {
                    e.printStackTrace();
                } catch (TimeoutException e) {
                    e.printStackTrace();
                } catch (BrokenBarrierException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }

    private static MemcachedConfiguration configuration = new MemcachedConfiguration();

    public static void add() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        //add
        List<TestMemcachedPO> list = new ArrayList<>();
        TestMemcachedPO po = new TestMemcachedPO();
        po.setId(1);
        po.setName("liu");
        po.setBirthday(new Date());

        TestMemcachedPO po1 = new TestMemcachedPO();
        po1.setId(2);
        po1.setName("zhang");
        po1.setBirthday(new Date());

        list.add(po);
        list.add(po1);
        client.add("test_add_list", 1000, list);

        boolean add = client.add("cilent_params_36475885_test", 900, "ok");
        System.out.println("add to memcached, result is:" + add);

        client.shutdown();
    }

    public static void set() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        //set
        boolean set = client.set("test-liu-2", 10, 200);
        System.out.println("set to memcached, result is:" + set);

        TestMemcachedPO po = new TestMemcachedPO();
        po.setId(1);
        po.setName("zhang");
        po.setBirthday(new Date());
        client.set("test-abc-1", 0, po);

        client.shutdown();
    }

    public static void replace() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        //replace
        boolean replace = client.replace("test-liu-2", 500, "not ok");
        System.out.println("replace to memcached, result is:" + replace);

        client.shutdown();
    }

    public static void append() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        //append
        TestMemcachedPO po = new TestMemcachedPO();
        po.setId(1);
        po.setName("liu");
        po.setBirthday(new Date());
        boolean append = client.append("test-liu-2", po);
        System.out.println("append to memcached, result is :" + append);

        client.shutdown();
    }

    public static void prepend() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        //append
        TestMemcachedPO po = new TestMemcachedPO();
        po.setId(1);
        po.setName("liu");
        po.setBirthday(new Date());
        boolean append = client.prepend("test-liu-2", po, 1000);
        System.out.println("append to memcached, result is :" + append);

        Object o = client.get("test-liu-2");
        System.out.println("after prepend:" + o);

        client.shutdown();
    }

    public static void getsAndCAS() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();

        GetsResponse<TestMemcachedPO> gets = client.gets("test-abc-1", 3);
        System.out.println("cas get from memcached, value is:" + gets.getValue());

        TestMemcachedPO po = gets.getValue();
        po.setId(po.getId() + 1);
        boolean cas = client.cas("test-abc-1", 0, po, gets.getCas());
        System.out.println("cas operation, result is:" + cas);

        System.out.println("after cas, value is:" + client.get("test-abc-1"));
        client.shutdown();
    }

    public static void cas() throws InterruptedException, MemcachedException, TimeoutException {
        MemcachedClient client = configuration.getXMClient();

        boolean cas = client.cas("test-abc-1", 0, new CASOperation<TestMemcachedPO>() {
            @Override
            public int getMaxTries() {
                return Integer.MAX_VALUE;
            }

            @Override
            public TestMemcachedPO getNewValue(long currentCAS, TestMemcachedPO currentValue) {
                if (null != currentValue) {
                    currentValue.setId(currentValue.getId() + 1);
                } else {
                    currentValue = new TestMemcachedPO();
                    currentValue.setId(1);
                }
                return currentValue;
            }
        });
        System.out.println("cas operation, result is:" + cas);
        System.out.println("after cas, value is:" + client.get("test-abc-1"));
    }

    public static void incrAndDecr() throws IOException, InterruptedException, MemcachedException, TimeoutException {
        MemcachedClient client = configuration.getXMClient();
        //incr/decr 操作的value必须是字符串形式的数字
        boolean set = client.set("test-liu-3", 900, "2000");

        long incr = client.incr("test-liu-3", 111L);
        System.out.println("value after incr:" + incr);

        long decr = client.decr("test-liu-3", 222);
        System.out.println("value after decr:" + decr);

        client.shutdown();
    }

    public static void get() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        TestMemcachedPO list = client.get("test-abc-1");
        System.out.println("get from memcached:" + list);

        client.shutdown();
    }

    public static void delete() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        boolean delete = client.delete("cilent_params_36475886");
        System.out.println("delete from memcached, result is:" + delete);

        client.shutdown();
    }

    public static void getStats() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        Map<InetSocketAddress, Map<String, String>> stats = client.getStats();
        Set<Map.Entry<InetSocketAddress, Map<String, String>>> entries = stats.entrySet();
        for (Map.Entry<InetSocketAddress, Map<String, String>> entry : entries) {
            InetSocketAddress address = entry.getKey();
            Map<String, String> value = entry.getValue();
            System.out.println("address is : " + address.getAddress().getHostAddress() + " --------value from map is---------");
            Set<Map.Entry<String, String>> entrySet = value.entrySet();
            for (Map.Entry<String, String> stringEntry : entrySet) {
                System.out.println(stringEntry.getKey() + "---" + stringEntry.getValue());
            }
        }

        client.shutdown();
    }

    public static void getAllKeys() throws InterruptedException, MemcachedException, TimeoutException, IOException {
        MemcachedClient client = configuration.getXMClient();
        InetSocketAddress address = new InetSocketAddress("192.168.17.230", 11211);
        KeyIterator keyIterator = client.getKeyIterator(address);
        while (keyIterator.hasNext()) {
            System.out.println(keyIterator.next());
        }

        client.shutdown();
    }

}
