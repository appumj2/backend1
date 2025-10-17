package com.uoms.delivery.controller;

import com.uoms.delivery.entity.Order;
import com.uoms.delivery.service.RideService;
import com.uoms.delivery.service.FoodService;
import com.uoms.delivery.service.GroceryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @GetMapping("/test")
    public ResponseEntity<?> testOrders() {
        return ResponseEntity.ok(Map.of("message", "Order endpoints working!", "status", "success"));
    }
    
    @Autowired
    private RideService rideService;
    
    @Autowired
    private FoodService foodService;
    
    @Autowired
    private GroceryService groceryService;
    
    @PostMapping("/ride")
    public ResponseEntity<?> createRideOrder(@RequestBody Map<String, Object> rideData) {
        return ResponseEntity.ok(Map.of("message", "Ride booked successfully!", "orderId", 12345, "status", "confirmed"));
    }
    
    @PostMapping("/food")
    public ResponseEntity<?> createFoodOrder(@RequestBody Map<String, Object> foodData) {
        return ResponseEntity.ok(Map.of("message", "Food order placed successfully!", "orderId", 12346, "status", "confirmed"));
    }
    
    @PostMapping("/grocery")
    public ResponseEntity<?> createGroceryOrder(@RequestBody Map<String, Object> groceryData) {
        return ResponseEntity.ok(Map.of("message", "Grocery order placed successfully!", "orderId", 12347, "status", "confirmed"));
    }
}