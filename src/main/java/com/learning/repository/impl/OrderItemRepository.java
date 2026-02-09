package com.learning.repository.impl;

import com.learning.entity.OnetoMany.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}