package com.dailyCodeBuffer.OrderService.service;

import com.dailyCodeBuffer.OrderService.model.OrderRequest;

public interface OrderService {
    long placeOrder(OrderRequest orderRequest);
}
