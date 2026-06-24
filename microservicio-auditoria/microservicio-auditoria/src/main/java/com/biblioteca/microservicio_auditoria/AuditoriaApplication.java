package com.biblioteca.microservicio_auditoria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient // Esto "enciende" la conexión con Eureka [1]
public class AuditoriaApplication {
	public static void main(String[] args) {
		SpringApplication.run(AuditoriaApplication.class, args);
	}
}