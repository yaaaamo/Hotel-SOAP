package com.example.HotelTP.agency.publisher;
import com.example.HotelTP.agency.service.AgencyServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import javax.xml.ws.Endpoint;

@Configuration
public class AgencyServicePublisher implements CommandLineRunner {
  private static final String SERVICE_URI = "http://localhost:8080/agencyservice";
  // URI du service
  @Override
  public void run(String... args) throws Exception {
    // Publication du service web
    Endpoint.publish(SERVICE_URI, new AgencyServiceImpl());
    System.err.println("Web Service successfully published at: " +
            SERVICE_URI);
    System.err.println("Server ready!"); // Message indiquant que le serveur
  } }

