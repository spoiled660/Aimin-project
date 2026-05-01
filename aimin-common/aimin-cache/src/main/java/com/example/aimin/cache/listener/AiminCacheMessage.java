package com.example.aimin.cache.listener;

import lombok.Data;

import java.io.Serializable;

@Data
public class AiminCacheMessage implements Serializable {

    private String cacheName;
    private Object key;
    private Long pid;

    public AiminCacheMessage(String cacheName, Object key, Long pid) {
        this.cacheName = cacheName;
        this.key = key;
        this.pid = pid;
    }
}
