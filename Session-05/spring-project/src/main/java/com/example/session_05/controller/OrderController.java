package com.example.session_05.controller;

import com.example.session_05.model.Order;
import com.example.session_05.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

  private final OrderService orderService;

  public OrderController(OrderService orderService) {
    this.orderService = orderService;
  }

  @GetMapping("/searchStatus")
  public ResponseEntity<List<Order>> searchByStatus(@RequestParam String status) {
    return ResponseEntity.ok(orderService.getOrdersByStatus(status));
  }

  @GetMapping("/searchByCustomer")
  public ResponseEntity<List<Order>> searchByCustomer(@RequestParam String customerName) {
    return ResponseEntity.ok(orderService.getOrdersByCustomerName(customerName));
  }
}
