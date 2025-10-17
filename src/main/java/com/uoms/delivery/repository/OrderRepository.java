package com.uoms.delivery.repository;

import com.uoms.delivery.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findByServiceType(Order.ServiceType serviceType);
    List<Order> findByStatus(Order.OrderStatus status);
}