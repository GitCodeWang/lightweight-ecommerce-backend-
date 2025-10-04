package com.example.controller;

import com.example.common.Result;
import com.example.service.ProductService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Resource
    private ProductService productService;

    @GetMapping("/getList")
    public Result getList() {
        return Result.success(productService.getList());
    }

    @GetMapping("/getById/{id}")
    public Result getById(@PathVariable Integer id) {
        return Result.success(productService.getById(id));
    }
}
