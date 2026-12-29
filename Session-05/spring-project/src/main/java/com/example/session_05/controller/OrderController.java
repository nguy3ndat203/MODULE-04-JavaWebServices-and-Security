package com.example.session_05.controller;

import com.example.session_05.model.Order;
import com.example.session_05.service.OrderService;

import org.springframework.data.domain.Page;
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

  // Câu 1: GET /api/v1/orders/sort?sortBy=totalPrice&dir=desc
  @GetMapping("/sort")
  public ResponseEntity<List<Order>> sortOrders(
      @RequestParam(defaultValue = "id") String sortBy,
      @RequestParam(defaultValue = "asc") String dir) {
    return ResponseEntity.ok(orderService.getAllOrdersSorted(sortBy, dir));
  }

  // Câu 2: GET /api/v1/orders/paging?page=0&size=5
  @GetMapping("/paging")
  public ResponseEntity<Page<Order>> getOrdersPaged(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "5") int size) {
    return ResponseEntity.ok(orderService.getOrdersPaged(page, size));
  }

  // Câu 3: GET /api/v1/orders/high-value
  @GetMapping("/high-value")
  public ResponseEntity<List<Order>> getHighValueOrders() {
    return ResponseEntity.ok(orderService.getHighValueOrders());
  }
}
