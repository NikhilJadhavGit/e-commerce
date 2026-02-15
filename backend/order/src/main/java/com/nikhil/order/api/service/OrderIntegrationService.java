package com.nikhil.order.api.service;

import com.nikhil.order.api.dto.CartResponseDTO;
import com.nikhil.order.api.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OrderIntegrationService {

    private final RestClient restClient;

    public OrderIntegrationService(@Qualifier("loadBalancedBuilder") RestClient.Builder restClient) {
        this.restClient = restClient.build();
    }

    public ProductResponse getProduct(String productId) {
        return restClient.get()
                .uri("http://product-ms/api/v1/products/{id}", productId)
                .retrieve()
                .body(ProductResponse.class);
    }

    public List<CartResponseDTO> getCart() {
        return restClient.get()
                .uri("http://cart-ms/api/v1/cart")
                .retrieve()
                .body(new ParameterizedTypeReference<List<CartResponseDTO>>() {});
    }

    public void clearCart() {
        restClient.delete()
                .uri("http://cart-ms/api/v1/cart")
                .retrieve()
                .toBodilessEntity();
    }
}

