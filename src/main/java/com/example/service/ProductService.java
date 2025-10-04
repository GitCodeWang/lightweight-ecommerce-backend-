package com.example.service;

import com.example.common.Result;
import com.example.entity.Product;
import com.example.mapper.ProductMapper;
import com.example.util.RedisUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class ProductService {

    @Resource
    private ProductMapper productMapper;

    @Resource
    private RedisUtil redisUtil;

    public List<Product> getList() {
        String cacheKey = "product:list"; // 缓存key(唯一标识)
        // 先查缓存
        if (redisUtil.hasKey(cacheKey)) {
            // 直接取Result，转成List<Product>
            System.out.println("商品列表：走Redis缓存");
            return (List<Product>) redisUtil.get(cacheKey).getData();
        }
        // 缓存没有，查数据库
        List<Product> productList = productMapper.getList();
        // 查数据库缓存（30分钟过期）
        redisUtil.set(cacheKey, Result.success(productList), 30, TimeUnit.MINUTES);
        return productList;
    }

    public Product getById(Integer id) {
        String cacheKey = "product:detail:" + id; // 缓存key（带商品ID，唯一）
        // 先查缓存
        if (redisUtil.hasKey(cacheKey)) {
            // 直接取Result，转成Product
            System.out.println("商品详情：走Redis缓存");
            return (Product) redisUtil.get(cacheKey).getData();
        }
        // 缓存没有，查数据库
        Product product = productMapper.getById(id);
        // 查数据库缓存（1小时过期）
        redisUtil.set(cacheKey, Result.success(product), 1, TimeUnit.HOURS);
        return product;
    }
}
