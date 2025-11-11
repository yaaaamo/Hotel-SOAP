package com.example.HotelTP.agency.service;

import com.example.HotelTP.agency.model.AgencyOffer;
import com.example.HotelTP.agency.model.Client;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.List;

@WebService(targetNamespace = "http://agency.example.com/soap")
public interface AgencyService {

  @WebMethod
  List<AgencyOffer> search(
          @WebParam(name="city")     String city,      // optional for now
          @WebParam(name="start")    String startISO,
          @WebParam(name="end")      String endISO,
          @WebParam(name="persons")  int persons,
          @WebParam(name="agencyId") String agencyId,
          @WebParam(name="password") String password
  );

  @WebMethod
  String book(
          @WebParam(name="offerId")  String offerId,
          @WebParam(name="agencyId") String agencyId,
          @WebParam(name="login")    String login,
          @WebParam(name="password") String password,
          @WebParam(name="mainGuest") Client mainGuest
  );
}
