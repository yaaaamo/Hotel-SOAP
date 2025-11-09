package com.example.HotelTP.server.publisher;

import com.example.HotelTP.server.service.HotelServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import javax.xml.ws.Endpoint;

@Configuration
public class HotelServicePublisher implements CommandLineRunner {
  private static final String SERVICE_URI = "http://localhost:8081/h1"; // URI du service

  @Override
  public void run(String... args) throws Exception {
    // Publication du service web
    Endpoint.publish(SERVICE_URI, new HotelServiceImpl());
    System.err.println("Web Service successfully published at: " + SERVICE_URI);
    System.err.println("H1 up at http://localhost:8081/h1?wsdl");
    System.err.println("Server ready!");
  }
}
