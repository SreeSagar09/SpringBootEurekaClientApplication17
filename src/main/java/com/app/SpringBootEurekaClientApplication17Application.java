package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@EnableEurekaClient
@SpringBootApplication
public class SpringBootEurekaClientApplication17Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootEurekaClientApplication17Application.class, args);
		System.out.println("SpringBootEurekaClientApplication17Application is started..");
	}

}
