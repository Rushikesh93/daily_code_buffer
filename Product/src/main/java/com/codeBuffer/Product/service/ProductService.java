package com.codeBuffer.Product.service;

import com.codeBuffer.Product.entity.Product;
import com.codeBuffer.Product.model.ProductRequest;
import com.codeBuffer.Product.model.ProductResponse;

public interface ProductService {
    long addProduct(ProductRequest productRequest);

    ProductResponse getProductById(long productId);

    void reduceQunatity(long productId, long quantity);
}
