package org.liu.memcached;

import net.rubyeye.xmemcached.CASOperation;
import net.rubyeye.xmemcached.GetsResponse;
import net.rubyeye.xmemcached.MemcachedClient;

public class XMemcachedUtil {
    private static MemcachedConfiguration configuration = new MemcachedConfiguration();

    public static <T> boolean cas(String key, CASOperation<T> operation) {
        try {
            MemcachedClient client = configuration.getXMClient();
            GetsResponse<T> gets = client.gets(key);
            if (null == gets) {
                System.out.println("failure");
                return false;
            }
            return client.cas(key, 0, gets, operation);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {

        XMemcachedUtil.cas("test-abc-1", new CASOperation<TestMemcachedPO>() {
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
    }
}
