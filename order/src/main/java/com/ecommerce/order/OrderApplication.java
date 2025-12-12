package com.ecommerce.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderApplication.class, args);

		System.out.println("---- Environment Debug ----");
		System.out.println("URL: " + System.getenv("SPRING_DATASOURCE_URL"));
		System.out.println("USER: " + System.getenv("SPRING_DATASOURCE_USERNAME"));
		System.out.println("PWD: " + System.getenv("SPRING_DATASOURCE_PASSWORD"));
		System.out.println("PORT: " + System.getenv("SERVER_PORT"));
	}
}