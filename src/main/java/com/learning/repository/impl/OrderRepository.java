package com.learning.repository.impl;

import com.learning.entity.OnetoMany.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}