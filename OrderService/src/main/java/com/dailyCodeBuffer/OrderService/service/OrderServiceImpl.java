package com.dailyCodeBuffer.OrderService.service;


import com.dailyCodeBuffer.OrderService.entity.Order;
import com.dailyCodeBuffer.OrderService.external.client.ProductService;
import com.dailyCodeBuffer.OrderService.model.OrderRequest;
import com.dailyCodeBuffer.OrderService.repository.OrderRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@Log4j2
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;


    @Override
    public long placeOrder(OrderRequest orderRequest) {
        log.info("Placing order Request "+ orderRequest);

        productService.reduceQuantity(orderRequest.getProductId(),orderRequest.getQuantity());

        log.info("Creating order with status CREATED");
        Order order = Order.builder()
                .amount(orderRequest.getTotalAmount())
                .orderStatus("CREATED")
                .productId(orderRequest.getProductId())
                .oderDate(Instant.now())
                .quantity(orderRequest.getQuantity())
                .build();
        order = orderRepository.save(order);
        log.info("Order placed successfully "+ order.getId());
        return order.getId();
    }
}
