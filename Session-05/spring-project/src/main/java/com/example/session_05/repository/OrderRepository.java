package com.example.session_05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.session_05.model.Order;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  // Lấy danh sách đơn hàng theo trạng thái
  List<Order> findByStatus(String status);

  // Lấy danh sách đơn hàng theo tên khách hàng (tìm gần đúng LIKE %name%)
  List<Order> findByCustomerNameContaining(String name);
}
