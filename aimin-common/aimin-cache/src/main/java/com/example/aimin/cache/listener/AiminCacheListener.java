package com.example.aimin.cache.listener;

import com.example.aimin.cache.AiminCache;
import com.example.aimin.cache.AiminCacheManager;
import com.github.benmanes.caffeine.cache.Cache;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.RedisTemplate;

public class AiminCacheListener implements MessageListener {

    private final RedisTemplate<String,Object> redisTemplate;

    private final AiminCacheManager aiminCacheManager;

    public AiminCacheListener(RedisTemplate<String, Object> redisTemplate, AiminCacheManager aiminCacheManager) {
        this.redisTemplate = redisTemplate;
        this.aiminCacheManager = aiminCacheManager;
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {

        byte[] body = message.getBody();
//        反序列化获取消息内容
        AiminCacheMessage aiminCacheMessage = (AiminCacheMessage)redisTemplate.getValueSerializer().deserialize(body);


        AiminCache cache = (AiminCache) aiminCacheManager.getCache(aiminCacheMessage.getCacheName());
        Cache<Object, Object> l1Cache = cache.getL1Cache();
        long pid = ProcessHandle.current().pid();
        if (pid !=aiminCacheMessage.getPid()) {
            l1Cache.invalidate(aiminCacheMessage.getKey());
        }


    }
}
