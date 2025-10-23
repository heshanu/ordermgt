package com.example.inventory.service;

import com.example.product.record.ProductRequest;
import com.example.product.record.ProductResponse;

import java.util.List;

public interface ProductService {
    public ProductResponse createProduct(ProductRequest productRequest);
    public List<ProductResponse> getAllProducts();

}
