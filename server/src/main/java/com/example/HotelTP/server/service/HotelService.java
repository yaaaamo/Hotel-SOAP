// service/HotelService.java
package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.HotelOffer;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.List;

@WebService
public interface HotelService {

  @WebMethod
  List<HotelOffer> search(
          @WebParam(name = "city")       String city,
          @WebParam(name = "checkIn")    String checkInISO,
          @WebParam(name = "checkOut")   String checkOutISO,
          @WebParam(name = "adults")     int adults,
          @WebParam(name = "children")   int children,
          @WebParam(name = "rooms")      int roomsCount,
          @WebParam(name = "minPrice")   double minPrice,
          @WebParam(name = "maxPrice")   double maxPrice,
          @WebParam(name = "minStars")   int minStars
  );

  @WebMethod
  String reserve(
          @WebParam(name = "hotelId")    String hotelId,
          @WebParam(name = "roomId")     String roomId,
          @WebParam(name = "quantity")   int quantity,
          @WebParam(name = "clientName") String clientName,
          @WebParam(name = "start")      String startISO,
          @WebParam(name = "end")        String endISO
  );
}
