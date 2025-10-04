package com.example.util;

import com.example.common.Result;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 *  Redis工具类
 */
@Component
public class RedisUtil {

    @Resource
    private RedisTemplate<String, Result> redisTemplate;

    // 存缓存（带过期时间，防堆积）
    public void set(String key, Result value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout,unit);
        System.out.println("缓存写入键" + key);
    }

    // 取缓存
    public Result get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // 判断key是否存在（避免重复查库）
    public Boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    // 删除缓存（下单后清商品缓存，保证数据新）
    public void delete(String key) {
        redisTemplate.delete(key);
    }
}
