package com.example.HotelTP.server.publisher;

import com.example.HotelTP.server.service.HotelServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import javax.xml.ws.Endpoint;

@Configuration
public class HotelServicePublisher implements CommandLineRunner {

  @Override
  public void run(String... args) throws Exception {

    String port = System.getProperty("server.port", "8081");
    String hotelId = System.getProperty("hotel.id", "H1");

    // construct endpoint URL dynamically
    String serviceUri = "http://localhost:" + port + "/" + hotelId.toLowerCase();

    // publish the web service
    Endpoint.publish(serviceUri, new HotelServiceImpl());

    System.err.println("✅ Web Service published for hotel " + hotelId);
    System.err.println("   → " + serviceUri + "?wsdl");
    System.err.println("Server ready on port " + port + "!");
  }
}
