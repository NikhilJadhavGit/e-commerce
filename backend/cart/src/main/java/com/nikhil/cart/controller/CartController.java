package com.nikhil.cart.controller;

import com.nikhil.cart.dto.request.CartRequestDTO;
import com.nikhil.cart.dto.response.CartResponseDTO;
import com.nikhil.cart.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;
    @PostMapping
    public CartResponseDTO addToCart(@RequestBody CartRequestDTO request,@RequestHeader("X-USER-ID") String userId){
        return cartService.addToCart(request,userId);
    }

    @GetMapping
    public List<CartResponseDTO> getCart(@RequestHeader("X-USER-ID") String userId){
        return cartService.getCart(userId);
    }

    @DeleteMapping("/one/{cartItemId}")
    public void deleteOneCartItem(@PathVariable long cartItemId,@RequestHeader("X-USER-ID") String userId){
        cartService.clearSingleQuantityCartItem(cartItemId,userId);
    }

    @DeleteMapping("/{cartItemId}")
    public void deleteCartItem(@PathVariable long cartItemId,@RequestHeader("X-USER-ID") String userId){
        cartService.deleteCartItem(cartItemId,userId);
    }

    @DeleteMapping
    public void clearCart(@RequestHeader("X-USER-ID") String userId){
        cartService.clearCart(userId);
    }

}
