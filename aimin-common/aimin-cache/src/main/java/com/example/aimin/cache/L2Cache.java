package com.example.aimin.cache;

import com.example.aimin.cache.config.AiminCacheProperties;
import com.example.aimin.cache.listener.AiminCacheMessage;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

public class L2Cache {
    private final RedisTemplate<String, Object> redisTemplate;

    private final AiminCacheProperties aiminCacheProperties;

//    private static L2Cache instance;

    public L2Cache(RedisTemplate<String, Object> redisTemplate,
                   AiminCacheProperties aiminCacheProperties) {
        this.redisTemplate = redisTemplate;
        this.aiminCacheProperties = aiminCacheProperties;
    }

    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key,value,
                aiminCacheProperties.getL2CacheExpire(), aiminCacheProperties.getCacheTimeUnit());
    }

    public void push(AiminCacheMessage message) {
        redisTemplate.convertAndSend(aiminCacheProperties.getRedisChannel(), message);
    }

    /*
       懒汉单例模式
    public static L2Cache getInstance(RedisTemplate<String, Object> redisTemplate,
                               AiminCacheProperties aiminCacheProperties) {
        if (instance == null) {
            instance=new L2Cache(redisTemplate, aiminCacheProperties);
        }
        return instance;
    }


     */
}
