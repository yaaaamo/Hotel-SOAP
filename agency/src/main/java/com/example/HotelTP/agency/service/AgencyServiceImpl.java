package com.example.HotelTP.agency.service;

import com.example.HotelTP.agency.model.AgencyOffer;
import com.example.HotelTP.agency.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.jws.WebService;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


@WebService(
        endpointInterface = "com.example.HotelTP.agency.service.AgencyService",
        targetNamespace   = "http://agency.example.com/soap",
        serviceName       = "AgencyService",
        portName          = "AgencyPort"
)
public class AgencyServiceImpl implements AgencyService {


  private com.example.HotelTP.agency.partners.h1.HotelService h1;
  private com.example.HotelTP.agency.partners.h2.HotelService h2;

  public AgencyServiceImpl() {
    try {
      h1 = new com.example.HotelTP.agency.partners.h1.HotelServiceImplService(
              new URL("http://localhost:8081/h1?wsdl"))
              .getHotelServiceImplPort();

      h2 = new com.example.HotelTP.agency.partners.h2.HotelServiceImplService(
              new URL("http://localhost:8082/h2?wsdl"))
              .getHotelServiceImplPort();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @Override
  public List<AgencyOffer> search(String city, String startISO, String endISO,
                                  int persons, String agencyId, String password) {
    System.out.println("DEBUG — h1=" + h1 + " , h2=" + h2);


    List<AgencyOffer> out = new ArrayList<AgencyOffer>();

    // ---- H1
    List<com.example.HotelTP.agency.partners.h1.AvailabilityOffer> p1 =
            h1.checkAvailability(agencyId, password, startISO, endISO, persons);
    for (com.example.HotelTP.agency.partners.h1.AvailabilityOffer o : p1) {
      AgencyOffer a = new AgencyOffer();
      a.setOfferId(o.getOfferId());                 // "H1-..."
      a.setHotelId(o.getOfferId().split("-")[0]);   // "H1"
      a.setHotelName(a.getHotelId());               // (you can improve later)
      a.setBeds(o.getBeds());
      a.setRoomType(String.valueOf(o.getRoomType()));
      a.setStart(o.getStart());
      a.setEnd(o.getEnd());
      a.setTotal(o.getPrice());                     // price already agency-adjusted by hotel
      out.add(a);
    }

    // ---- H2
    List<com.example.HotelTP.agency.partners.h2.AvailabilityOffer> p2 =
            h2.checkAvailability(agencyId, password, startISO, endISO, persons);
    for (com.example.HotelTP.agency.partners.h2.AvailabilityOffer o : p2) {
      AgencyOffer a = new AgencyOffer();
      a.setOfferId(o.getOfferId());                 // "H2-..."
      a.setHotelId(o.getOfferId().split("-")[0]);   // "H2"
      a.setHotelName(a.getHotelId());
      a.setBeds(o.getBeds());
      a.setRoomType(String.valueOf(o.getRoomType()));
      a.setStart(o.getStart());
      a.setEnd(o.getEnd());
      a.setTotal(o.getPrice());
      out.add(a);
    }

    out.sort(Comparator.comparingDouble(AgencyOffer::getTotal));
    return out;
  }

  @Override
  public String book(String offerId, String agencyId, String login,
                     String password, Client mainGuest) {

    String[] parts = offerId.split("-"); // no named args in Java
    String hotel = parts.length > 0 ? parts[0] : "";

    if ("H1".equals(hotel)) {
      com.example.HotelTP.agency.partners.h1.Client g =
              new com.example.HotelTP.agency.partners.h1.Client();
      g.setName(mainGuest.getName());
      g.setEmail(mainGuest.getEmail());
      return h1.book(agencyId, login, password, offerId, g);

    } else if ("H2".equals(hotel)) {
      com.example.HotelTP.agency.partners.h2.Client g =
              new com.example.HotelTP.agency.partners.h2.Client();
      g.setName(mainGuest.getName());
      g.setEmail(mainGuest.getEmail());
      return h2.book(agencyId, login, password, offerId, g);
    }

    return "ERROR: Unknown offer";
  }
}
