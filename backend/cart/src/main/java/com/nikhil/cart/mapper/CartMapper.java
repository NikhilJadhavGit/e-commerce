package com.nikhil.cart.mapper;

import com.nikhil.cart.dto.request.CartRequestDTO;
import com.nikhil.cart.dto.response.CartResponseDTO;
import com.nikhil.cart.model.CartItem;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CartMapper {

    // CREATE
    CartItem toEntity(CartRequestDTO request);

    // UPDATE (partial update)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(CartRequestDTO request, @MappingTarget CartItem cartItem);

    // READ (full view)

    CartResponseDTO toResponse(CartItem product);
}

