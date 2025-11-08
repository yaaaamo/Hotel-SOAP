package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.Hotel;

import javax.jws.WebService;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@WebService(endpointInterface = "com.example.HotelTP.server.service.HotelService")
public class HotelServiceImpl implements HotelService {

  private final List<Hotel> hotels = new ArrayList<>();

  public HotelServiceImpl() {
    hotels.add(new Hotel("H1", "Grand Occitanie", "Montpellier", 4, 120));
    hotels.add(new Hotel("H2", "Azur Palace", "Nice", 3, 90));
  }

  @Override
  public List<Hotel> search(String city, int stars) {
    return hotels.stream()
            .filter(h -> h.getCity().equalsIgnoreCase(city) && h.getStars() >= stars)
            .collect(Collectors.toList());
  }

  @Override
  public String reserve(String hotelId, String client, String card) {
    System.out.println("Received reservation for hotel " + hotelId + " from " + client);
    return "CONF-" + hotelId + "-" + new Random().nextInt(9999);
  }



}
