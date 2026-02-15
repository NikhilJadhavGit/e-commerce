package com.nikhil.order.controller;

import com.nikhil.order.dto.response.OrderResponseDTO;
import com.nikhil.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    private final OrderService orderService;
    @PostMapping
    public OrderResponseDTO checkout(@RequestHeader("X-USER-ID") String userId){
        return orderService.checkout(userId);
    }

    @GetMapping
    public List<OrderResponseDTO> getOrders(@RequestHeader("X-USER-ID") String userId){
        return orderService.getOrders(userId);
    }

    @GetMapping("/{id}")
    public OrderResponseDTO getOrder(@RequestHeader("X-USER-ID") String userId,@PathVariable("id") long orderId){
        return orderService.getOrder(userId,orderId);
    }
}
