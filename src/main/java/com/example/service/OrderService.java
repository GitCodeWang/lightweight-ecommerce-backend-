package com.example.service;

import com.example.entity.Order;
import com.example.mapper.OrderMapper;
import com.example.util.KafkaUtil;
import com.example.util.MongoUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
public class OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private KafkaUtil kafkaUtil;

    @Resource
    private MongoUtil mongoUtil;

    public void add(Order order) {
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        orderMapper.add(order);
        kafkaUtil.sendOrderMsg(order);
        mongoUtil.saveUserBehavior(order.getUserId(), "下单", order.getProductId());
    }
}
