package com.example.scriptkill.repository;

import com.example.scriptkill.entity.BookingOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingOrderRepository extends JpaRepository<BookingOrder, Long> {
    List<BookingOrder> findByUserId(Long userId);
    List<BookingOrder> findByOrderNo(String orderNo);
}