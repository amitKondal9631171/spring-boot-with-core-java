package com.learning.controller.relations;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.entity.OnetoMany.Order;
import com.learning.entity.OnetoMany.OrderItemResponse;
import com.learning.entity.OnetoMany.OrderResponse;
import com.learning.service.impl.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OneToManyOrderController {


    private final OrderService orderService;

    public OneToManyOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        orderService.createOrder(order);
        return "Record created";
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id) {
        Order order =  orderService.getOrder(id);

        ObjectMapper mapper = new ObjectMapper();


        return toResponse(order); // don't expose entity directly serialization is failing. Use DTO instead
    }
    public OrderResponse toResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
       // response.setCustomerName(order.getCustomerName());

        List<OrderItemResponse> items = order.getItems().stream()
                .map(item -> {
                    OrderItemResponse ir = new OrderItemResponse();
                    ir.setProductName(item.getProductName());
                    ir.setQuantity(item.getQuantity());
                    ir.setPrice(item.getPrice());
                    return ir;
                })
                .toList();

        response.setItems(items);
        return response;
    }
}
