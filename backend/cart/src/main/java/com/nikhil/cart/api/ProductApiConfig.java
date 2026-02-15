package com.nikhil.cart.api;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.client.RestClient;

@Configuration
public class ProductApiConfig {

    @Bean
//    @Lazy
//    @LoadBalanced
    RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }
    @Bean
    RestClient productApiRestClient(RestClient.Builder builder){
        return builder.baseUrl("http://product-ms").build();
    }
}
