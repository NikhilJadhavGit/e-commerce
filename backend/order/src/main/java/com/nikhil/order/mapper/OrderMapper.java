package com.nikhil.order.mapper;

import com.nikhil.order.dto.response.OrderItemResponseDTO;
import com.nikhil.order.dto.response.OrderResponseDTO;
import com.nikhil.order.model.Order;
import com.nikhil.order.model.OrderItem;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "orderId", source = "id")
    OrderResponseDTO toResponse(Order order);

    OrderItemResponseDTO toItemResponse(OrderItem item);
}

