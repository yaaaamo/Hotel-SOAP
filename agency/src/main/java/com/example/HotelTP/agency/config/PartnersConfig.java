package com.example.HotelTP.agency.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.MalformedURLException;
import java.net.URL;

/** Creates SOAP client proxies for partner hotels (wsimport outputs). */
@Configuration
public class PartnersConfig {

  // You can hardcode or move these to application.properties
  private static final String H1_WSDL = "http://localhost:8081/h1?wsdl";
  private static final String H2_WSDL = "http://localhost:8082/h2?wsdl";

  @Bean
  public com.example.HotelTP.agency.partners.h1.HotelService h1Proxy()
          throws MalformedURLException {
    return new com.example.HotelTP.agency.partners.h1.HotelServiceImplService(new URL(H1_WSDL))
            .getHotelServiceImplPort();
  }

  @Bean
  public com.example.HotelTP.agency.partners.h2.HotelService h2Proxy()
          throws MalformedURLException {
    return new com.example.HotelTP.agency.partners.h2.HotelServiceImplService(new URL(H2_WSDL))
            .getHotelServiceImplPort();
  }
}
