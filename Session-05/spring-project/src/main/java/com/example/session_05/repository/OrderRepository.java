package com.example.session_05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.session_05.model.Order;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

  // Lấy danh sách đơn hàng theo trạng thái
  List<Order> findByStatus(String status);

  // Lấy danh sách đơn hàng theo tên khách hàng (tìm gần đúng LIKE %name%)
  List<Order> findByCustomerNameContaining(String name);

  // Câu 3: Lấy danh sách đơn hàng có tổng tiền > tổng tiền trung bình của tháng
  // hiện tại
  @Query("SELECT o FROM Order o " +
      "WHERE MONTH(o.createdAt) = MONTH(CURRENT_DATE) " +
      "AND YEAR(o.createdAt) = YEAR(CURRENT_DATE) " +
      "AND o.totalPrice > (" +
      "    SELECT AVG(o2.totalPrice) FROM Order o2 " +
      "    WHERE MONTH(o2.createdAt) = MONTH(CURRENT_DATE) " +
      "    AND YEAR(o2.createdAt) = YEAR(CURRENT_DATE)" +
      ")")
  List<Order> findHighValueOrdersInCurrentMonth();
}
