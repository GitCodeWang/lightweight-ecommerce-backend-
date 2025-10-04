package com.example.util;

import com.example.entity.Order;
import jakarta.annotation.Resource;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 *  Kafka工具类
 */
@Component
public class KafkaUtil {

    @Resource
    private KafkaTemplate<String, Order> kafkaTemplate;

    // 发送订单到kafka
    public void sendOrderMsg(Order order) {
        kafkaTemplate.send("order-topic", order.getId().toString(), order);
        System.out.println("Kafka 发送订单消息成功：订单ID=" + order.getId());
    }
}
