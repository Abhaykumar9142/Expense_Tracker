package com.Abhay.ChaiDemo.Controller;


import com.Abhay.ChaiDemo.Module.CreateOrderDto;
import com.Abhay.ChaiDemo.Module.OrderDto;
import com.Abhay.ChaiDemo.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users/{userId}/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@PathVariable Long userId, @RequestBody CreateOrderDto createOrderDto){
        return new ResponseEntity<>(orderService.createOrder(userId,createOrderDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getOrdersById(@PathVariable Long userId){
        return new ResponseEntity<>(orderService.getOrdersById(userId),HttpStatus.OK);
    }




}
