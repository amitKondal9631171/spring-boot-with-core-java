package com.learning.entity.OnetoMany;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponse {
    Long id;
    List<OrderItemResponse> items;
}