package com.uoms.delivery.service;

import com.uoms.delivery.entity.Order;
import com.uoms.delivery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoodService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    public Order createFoodOrder(Order order) {
        order.setServiceType(Order.ServiceType.FOOD);
        order.setStatus(Order.OrderStatus.PENDING);
        return orderRepository.save(order);
    }
    
    public List<Order> getFoodOrders() {
        return orderRepository.findByServiceType(Order.ServiceType.FOOD);
    }
    
    public Order updateFoodStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order != null) {
            order.setStatus(status);
            return orderRepository.save(order);
        }
        return null;
    }
}