package com.nikhil.cart.service;

import com.nikhil.cart.dto.request.CartRequestDTO;
import com.nikhil.cart.dto.response.CartResponseDTO;
import com.nikhil.cart.exception.NotFoundException;
import com.nikhil.cart.mapper.CartMapper;
import com.nikhil.cart.model.CartItem;
import com.nikhil.cart.repository.CartItemRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private final CartMapper cartMapper;
    private final CartItemRepo cartItemRepo;
//    private final RestClient productRestClient;
    public CartResponseDTO addToCart(CartRequestDTO cartReqDTO, String userId){
        //Validate from product service
//        if(!productExists(cartReqDTO.getProductId())){
//            throw new NotFoundException("Product not found");
//        }
        //Validate if the product is already in the cart
        Optional<CartItem> cartItemOptional = cartItemRepo.findByProductIdAndUserId(cartReqDTO.getProductId(),userId);
        CartItem cartItem;
        if(cartItemOptional.isPresent()){
            cartItem = cartItemOptional.get();
            cartItem.setQuantity(cartItem.getQuantity()+cartReqDTO.getQuantity());
        }else{
            cartItem = cartMapper.toEntity(cartReqDTO);
            cartItem.setUserId(userId);
            cartItem = cartItemRepo.save(cartItem);
        }
        return cartMapper.toResponse(cartItem);

    }

    public List<CartResponseDTO> getCart(String userId){
        List<CartItem> cartItemList = cartItemRepo.findByUserId(userId);
        return cartItemList.stream().map((cartMapper::toResponse)).toList();
    }

    public void deleteCartItem(long id,String userId){
        Optional<CartItem> cartItemOptional = cartItemRepo.findById(id);
        if(cartItemOptional.isPresent() && cartItemOptional.get().getUserId().equals(userId)){
            cartItemRepo.deleteById(cartItemOptional.get().getId());
        }else{
            throw new NotFoundException("The cart item is absent from your cart");
        }
    }

    public void clearSingleQuantityCartItem(long id,String userId){
        Optional<CartItem> cartItemOptional = cartItemRepo.findById(id);
        if(cartItemOptional.isPresent() && cartItemOptional.get().getUserId().equals(userId)){
            CartItem cartItem = cartItemOptional.get();
            if(cartItem.getQuantity()-1>0){
                cartItem.setQuantity(cartItem.getQuantity()-1);
            }else{
                cartItemRepo.deleteById(cartItem.getId());
            }
        }else{
            throw new NotFoundException("The cart item is absent from your cart");
        }
    }

    public void clearCart(String userId){
        cartItemRepo.deleteByUserId(userId);
    }

//    private boolean productExists(long productId) {
//        try {
//            productRestClient
//                    .get()
//                    .uri("api/v1/products/{id}", productId)
//                    .retrieve()
//                    .toBodilessEntity(); // no response body needed
//
//            return true;
//
//        } catch (HttpClientErrorException.NotFound ex) {
//            return false;
//        }
//    }
}
