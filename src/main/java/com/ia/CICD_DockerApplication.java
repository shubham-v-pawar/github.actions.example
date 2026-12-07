package com.ia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CICD_DockerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CICD_DockerApplication.class, args);
		System.out.println("service has been started....");
	}

}
