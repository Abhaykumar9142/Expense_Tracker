package com.Abhay.ChaiDemo.Service;

import com.Abhay.ChaiDemo.Entity.Order;
import com.Abhay.ChaiDemo.Entity.User;
import com.Abhay.ChaiDemo.Exception.UserNotFoundException;
import com.Abhay.ChaiDemo.Module.CreateOrderDto;
import com.Abhay.ChaiDemo.Module.OrderDto;
import com.Abhay.ChaiDemo.Module.CreateUserDto;
import com.Abhay.ChaiDemo.Repo.OrderRepo;
import com.Abhay.ChaiDemo.Repo.UserRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final UserRepo userRepo;

    @Transactional
    public OrderDto createOrder(Long userId, CreateOrderDto createOrderDto) {
        User user=userRepo.findById(userId).orElseThrow(()->new UserNotFoundException("USER_NOT_FOUND: "+userId));

        Order order=new Order();
        order.setUser(user);
        order.setProductName(createOrderDto.getProductName());
        Order savedOrder=orderRepo.save(order);
        return new OrderDto(savedOrder.getOrderId(), savedOrder.getProductName(),
                new CreateUserDto(order.getUser().getUserId(),order.getUser().getName(),order.getUser().getEmail(),null)  );

    }

    public List<OrderDto> getOrdersById(Long userId) {
        List<Order>orders=orderRepo.findByUser_UserId(userId);
        List<OrderDto> orderDtos=new ArrayList<>();
        orders.forEach(order->{
                 OrderDto orderDto=new OrderDto(order.getOrderId(),order.getProductName(),
                         new CreateUserDto(order.getUser().getUserId(),order.getUser().getName(),order.getUser().getEmail(),null)    );
                 orderDtos.add(orderDto);
    });
    return orderDtos;
}
}
