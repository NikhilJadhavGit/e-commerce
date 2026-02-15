package com.nikhil.order.api.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.restclient.autoconfigure.RestClientBuilderConfigurer;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class RestClientConfig {


    @Bean
    @LoadBalanced
    public RestClient.Builder loadBalancedBuilder(RestClientBuilderConfigurer configurer) {
        RestClient.Builder builder = RestClient.builder();
        configurer.configure(builder);
        builder.requestInterceptor((req, body, execution) -> {

            ServletRequestAttributes attrs =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

            if (attrs != null) {
                String userId = attrs.getRequest().getHeader("X-USER-ID");

                if (userId != null) {
                    req.getHeaders().add("X-USER-ID", userId);
                }
            }

            return execution.execute(req, body);
        });
        return builder;
    }

    @Primary
    @Bean
    public RestClient.Builder standardClientBuilder(RestClientBuilderConfigurer configurer) {
        RestClient.Builder builder = RestClient.builder();
        return configurer.configure(builder);
    }

    @Primary
    @Bean
    public RestClient standardClient(@Qualifier("standardClientBuilder") RestClient.Builder builder) {
       return builder.build();
    }
}
