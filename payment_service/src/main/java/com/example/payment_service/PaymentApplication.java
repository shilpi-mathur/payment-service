package com.example.payment_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class PaymentApplication {

	public static void main(String[] args) {
        // Save the ApplicationContext to a variable
        SpringApplication.run(PaymentApplication.class, args);
		}
		
	}		
