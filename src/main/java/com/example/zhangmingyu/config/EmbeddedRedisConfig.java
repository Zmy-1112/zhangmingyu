package com.example.zhangmingyu.config;

import org.springframework.context.annotation.Configuration;
import redis.embedded.RedisServer;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Configuration
public class EmbeddedRedisConfig {

    private RedisServer redisServer;

    @PostConstruct
    public void startRedis() {
        try {

            redisServer = RedisServer.builder()
                    .port(6379)
                    .setting("maxmemory 128M")
                    .build();
            redisServer.start();
            System.out.println("✅ 嵌入式 Redis 已启动，端口 6379");
        } catch (Exception e) {
            System.err.println("❌ 嵌入式 Redis 启动失败: " + e.getMessage());
            throw new RuntimeException("无法启动嵌入式 Redis，请检查网络或手动安装 Redis", e);
        }
    }

    @PreDestroy
    public void stopRedis() {
        if (redisServer != null) {
            redisServer.stop();
            System.out.println("✅ 嵌入式 Redis 已停止");
        }
    }
}