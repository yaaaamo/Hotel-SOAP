package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.Hotel;

import javax.jws.WebMethod;
import javax.jws.WebService;
import java.util.List;

@WebService
public interface HotelService {
  @WebMethod
  List<Hotel> search(String city, int stars);

  @WebMethod
  String reserve(String hotelId, String clientName, String creditCard);
}
