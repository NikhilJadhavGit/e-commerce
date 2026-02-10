package com.nikhil.product;

import com.nikhil.product.model.Product;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@SpringBootApplication
public class ProductMsApplication {



	public static void main(String[] args) {
		SpringApplication.run(ProductMsApplication.class, args);

		System.out.println("Product application started");
	}

}
