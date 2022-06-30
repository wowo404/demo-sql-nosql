package org.liu.ehcache3;

import org.ehcache.Cache;
import org.ehcache.CacheManager;
import org.ehcache.config.builders.CacheConfigurationBuilder;
import org.ehcache.config.builders.CacheManagerBuilder;
import org.ehcache.config.builders.ResourcePoolsBuilder;

/**
 * @Author lzs
 * @Date 2022/6/30 16:38
 **/
public class Ehcache3Test {

    public static void main(String[] args) {
        test();
    }

    public static void test() {
        try (CacheManager cacheManager = CacheManagerBuilder.newCacheManagerBuilder()
                .withCache("preConfigured",
                        CacheConfigurationBuilder.newCacheConfigurationBuilder(Long.class, String.class, ResourcePoolsBuilder.heap(10)))
                .build()) {

            cacheManager.init();

            Cache<Long, String> preConfigured =
                    cacheManager.getCache("preConfigured", Long.class, String.class);

            Cache<Long, String> myCache = cacheManager.createCache("myCache",
                    CacheConfigurationBuilder.newCacheConfigurationBuilder(Long.class, String.class, ResourcePoolsBuilder.heap(10)));

            myCache.put(1L, "da one!");
            String value = myCache.get(1L);

            cacheManager.removeCache("preConfigured");
            //如果不使用try-with-resources快，则要把close放入finally代码块
//            cacheManager.close();
        }
    }

}
