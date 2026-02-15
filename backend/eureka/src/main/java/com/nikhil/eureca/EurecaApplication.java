package com.nikhil.eureca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurecaApplication {

	public static void main(String[] args) {

		SpringApplication.run(EurecaApplication.class, args);
		System.out.println("Eureca application started");
	}

}
