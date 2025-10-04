package com.example.util;

import com.example.entity.UserBehaviorMongo;
import jakarta.annotation.Resource;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 *  MongoDB工具类
 */
@Component
public class MongoUtil {

    @Resource
    private MongoTemplate mongoTemplate;

    // 存储用户行为到mongoDB
    public void saveUserBehavior(Integer userId, String behaviorType, Integer productId) {
        UserBehaviorMongo entity = new UserBehaviorMongo();
        entity.setUserId(userId);
        entity.setBehaviorType(behaviorType);
        entity.setProductId(productId);
        entity.setCreateTime(LocalDateTime.now());
        mongoTemplate.save(entity);
        System.out.println("MongoDB 存储用户行为成功：用户ID=" + userId);
    }
}
