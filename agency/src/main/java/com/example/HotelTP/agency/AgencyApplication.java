package com.example.HotelTP.agency;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.example.HotelTP.agency.model",
        "com.example.HotelTP.agency.service",
        "com.example.HotelTP.agency.publisher",
        "com.example.HotelTP.agency.config"
})
public class AgencyApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgencyApplication.class, args);
	}

}
