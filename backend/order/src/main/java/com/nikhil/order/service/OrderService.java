package com.nikhil.order.service;

import com.nikhil.order.api.dto.CartResponseDTO;
import com.nikhil.order.api.dto.ProductResponse;
import com.nikhil.order.api.service.OrderIntegrationService;
import com.nikhil.order.dto.response.OrderResponseDTO;
import com.nikhil.order.event.OrderCreatedEvent;
import com.nikhil.order.exception.NotFoundException;
import com.nikhil.order.mapper.OrderMapper;
import com.nikhil.order.message.OrderEventPublisher;
import com.nikhil.order.model.Order;
import com.nikhil.order.model.OrderItem;
import com.nikhil.order.model.OrderStatus;
import com.nikhil.order.repository.OrdersRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final OrderMapper orderMapper;
    private final OrdersRepo ordersRepo;
    private final OrderIntegrationService orderIntegrationService;
    private final OrderEventPublisher eventPublisher;
    public OrderResponseDTO checkout(String userId){
        List<CartResponseDTO> cartItems = orderIntegrationService.getCart();
        if(cartItems.isEmpty()){
            throw new NotFoundException("Cart is empty");
        }
        Order order = new Order();
        order.setUserId(userId);
        order.setCurrency("INR");
        order.setStatus(OrderStatus.CREATED);
        order.setVersion(0L);
        List<OrderItem> orderItems = cartItems.parallelStream().map(cartItem -> {
            ProductResponse productResponse = orderIntegrationService.getProduct(cartItem.getProductId().toString());
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(productResponse.getId());
            orderItem.setProductName(productResponse.getName());
            orderItem.setPrice(productResponse.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setLineTotal(productResponse.getPrice().multiply(new BigDecimal(cartItem.getQuantity())));
            return orderItem;
        }).toList();
        order.setTotalAmount(orderItems.stream().map(OrderItem::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add));
        for(OrderItem orderItem : orderItems){
            orderItem.setOrder(order);
        }
        order.setItems(orderItems);

        order = ordersRepo.save(order);
        orderIntegrationService.clearCart();
        eventPublisher.publish(new OrderCreatedEvent(
                order.getId(),
                order.getUserId(),
                order.getTotalAmount(),
                order.getCurrency()
        ));
       return orderMapper.toResponse(order);
    }

    public List<OrderResponseDTO> getOrders(String userId){
        return ordersRepo.findByUserIdOrderByCreatedAtDesc(userId).stream().map(orderMapper::toResponse).toList();
    }

    public OrderResponseDTO getOrder(String userId, long orderId) {
        Optional<Order> order = ordersRepo.findByIdAndUserId(orderId,userId);
        if(order.isEmpty()){
            throw new NotFoundException("Order does not exists");
        }
        return orderMapper.toResponse(order.get());
    }
}
