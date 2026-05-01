package com.example.aimin.cache;


import com.example.aimin.cache.listener.AiminCacheMessage;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.support.AbstractValueAdaptingCache;

import java.util.concurrent.Callable;

@Slf4j
@Getter
public class AiminCache extends AbstractValueAdaptingCache {

    private String cacheName;

    private Cache<Object,Object> l1Cache;

    private L2Cache l2Cache;

    public AiminCache(boolean allowNullValues, String cacheName, Cache<Object,Object> l1Cache, L2Cache l2Cache) {
        super(allowNullValues);
        this.cacheName = cacheName;
        this.l1Cache = l1Cache;
        this.l2Cache = l2Cache;
    }

     /*
     *  首先从一级缓存(Caffeine)中获取数据
     *  如果没有数据的情况下,从二级缓存(redis)中获取数据
     *  从二级缓存中获取数据后放入一级缓存中
     * */
    @Override
    protected Object lookup(Object key) {
        Object value = l1Cache.getIfPresent(key);
        if (value != null) {
            return value;
        }
        value=l2Cache.get(getKey(key));
        l1Cache.put(key,toStoreValue(value));
        return value;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public Object getNativeCache() {
        return null;
    }

    @Override
    public <T> T get(Object key, Callable<T> valueLoader) {
        return null;
    }

    @Override
    public void put(Object key, Object value) {
        l2Cache.set(getKey(key),toStoreValue(value));
        l1Cache.put(key,toStoreValue(value));
        push(key);

    }

    @Override
    public void evict(Object key) {

    }

    @Override
    public void clear() {

    }

    private String getKey(Object key) {
        return cacheName + ":" + key;
    }

    private void push(Object key) {
        long pid = ProcessHandle.current().pid();
        AiminCacheMessage aiminCacheMessage = new AiminCacheMessage(cacheName, key, pid);
        l2Cache.push(aiminCacheMessage);
    }
}
