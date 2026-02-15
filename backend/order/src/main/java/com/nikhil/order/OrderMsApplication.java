package com.nikhil.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class OrderMsApplication {



	public static void main(String[] args) {
		SpringApplication.run(OrderMsApplication.class, args);

		System.out.println("Order application started");
	}

}
