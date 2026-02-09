package com.learning.entity.OnetoMany;

import lombok.Data;

@Data
public class OrderItemResponse {
    private String productName;
    private int quantity;
    private double price;
}
