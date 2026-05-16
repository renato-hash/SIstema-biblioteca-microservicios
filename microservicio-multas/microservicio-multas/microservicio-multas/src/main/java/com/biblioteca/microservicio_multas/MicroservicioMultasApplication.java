package com.biblioteca.microservicio_multas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients; // Requisito para comunicación sincrónica

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class MicroservicioMultasApplication {
	public static void main(String[] args) {
		SpringApplication.run(MicroservicioMultasApplication.class, args);
	}
}