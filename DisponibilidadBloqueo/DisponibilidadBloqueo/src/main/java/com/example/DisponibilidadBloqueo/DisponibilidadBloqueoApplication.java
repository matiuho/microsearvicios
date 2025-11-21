package com.example.DisponibilidadBloqueo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DisponibilidadBloqueoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DisponibilidadBloqueoApplication.class, args);
	}

}
