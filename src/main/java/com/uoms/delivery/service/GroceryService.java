package com.uoms.delivery.service;

import com.uoms.delivery.entity.Order;
import com.uoms.delivery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GroceryService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    public Order createGroceryOrder(Order order) {
        order.setServiceType(Order.ServiceType.GROCERY);
        order.setStatus(Order.OrderStatus.PENDING);
        return orderRepository.save(order);
    }
    
    public List<Order> getGroceryOrders() {
        return orderRepository.findByServiceType(Order.ServiceType.GROCERY);
    }
    
    public Order updateGroceryStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order != null) {
            order.setStatus(status);
            return orderRepository.save(order);
        }
        return null;
    }
}