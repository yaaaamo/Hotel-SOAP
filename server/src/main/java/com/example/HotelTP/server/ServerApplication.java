package com.example.HotelTP.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.example.HotelTP.server.model",
        "com.example.HotelTP.server.service",
        "com.example.HotelTP.server.publisher"

})

public class ServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServerApplication.class, args);
	}

}
