package com.example.aimin.cache;

import com.example.aimin.cache.config.AiminCacheProperties;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class AiminCacheManager implements CacheManager {

    private final Map<String, Cache> cacheMap = new ConcurrentHashMap<>(16);

    private boolean dynamic;

    private boolean allowNullValues;

    private RedisTemplate<String, Object> redisTemplate;

    private AiminCacheProperties  aiminCacheProperties;

    private L2Cache l2Cache;

    public AiminCacheManager(AiminCacheProperties aiminCacheProperties,L2Cache l2Cache) {
        this.dynamic = aiminCacheProperties.isDynamic();
        this.allowNullValues = aiminCacheProperties.isAllowNullValues();
        this.aiminCacheProperties = aiminCacheProperties;
        this.l2Cache = l2Cache;
    }

    @Override
    public Cache getCache(String name) {
      Cache cache = this.cacheMap.get(name);
        if (cache == null && this.dynamic) {
            cache = this.cacheMap.computeIfAbsent(name, this::createAiminCache);
        }

        return cache;
    }


    @Override
    public Collection<String> getCacheNames() {
        return Collections.unmodifiableSet(this.cacheMap.keySet());
    }

    private Cache createAiminCache(String cacheName) {
        com.github.benmanes.caffeine.cache.Cache<Object, Object> l1Cache = Caffeine.newBuilder()
                .maximumSize(aiminCacheProperties.getL1CacheMaxSize())
                .expireAfterWrite(aiminCacheProperties.getL1CacheExpire(), aiminCacheProperties.getCacheTimeUnit()).build();
        return new AiminCache(allowNullValues,cacheName,l1Cache,l2Cache);
    }
}
