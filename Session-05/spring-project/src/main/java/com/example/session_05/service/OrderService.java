package com.example.session_05.service;

import com.example.session_05.model.Order;
import com.example.session_05.repository.OrderRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

  private final OrderRepository orderRepository;

  public OrderService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  public List<Order> getOrdersByStatus(String status) {
    return orderRepository.findByStatus(status);
  }

  public List<Order> getOrdersByCustomerName(String name) {
    return orderRepository.findByCustomerNameContaining(name);
  }

  // Câu 1: Sắp xếp đơn hàng theo trường và hướng (asc/desc)
  public List<Order> getAllOrdersSorted(String field, String direction) {
    Sort sort = direction.equalsIgnoreCase("desc")
        ? Sort.by(field).descending()
        : Sort.by(field).ascending();
    return orderRepository.findAll(sort);
  }

  // Câu 2: Phân trang, mặc định sắp xếp theo createdAt mới nhất
  public Page<Order> getOrdersPaged(int page, int size) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
    return orderRepository.findAll(pageable);
  }

  // Câu 3: Lấy danh sách đơn hàng giá trị cao hơn trung bình tháng hiện tại
  public List<Order> getHighValueOrders() {
    return orderRepository.findHighValueOrdersInCurrentMonth();
  }
}
