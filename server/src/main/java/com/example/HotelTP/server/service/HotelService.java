// service/HotelService.java
package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.AvailabilityOffer;
import com.example.HotelTP.server.model.Client;
import com.example.HotelTP.server.model.HotelOffer;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.List;

@WebService(targetNamespace = "http://hotel.example.com/soap")
public interface HotelService {

  // Service web 1 : disponibilités par agence
  @WebMethod
  List<AvailabilityOffer> checkAvailability(
          @WebParam(name="agencyId") String agencyId,
          @WebParam(name="password") String password,
          @WebParam(name="start") String startISO,
          @WebParam(name="end") String endISO,
          @WebParam(name="persons") int persons
  );


  // Service web 2 : réservation via agence
  @WebMethod
  String book(
          @WebParam(name="agencyId") String agencyId,
          @WebParam(name="login")    String login,
          @WebParam(name="password") String password,
          @WebParam(name="offerId")  String offerId,
          @WebParam(name="mainGuest") Client mainGuest
  );
}
