package com.example.mapper;

import com.example.entity.Product;

import java.util.List;

public interface ProductMapper {
    List<Product> getList();

    Product getById(Integer id);
}
