
package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.*;

import javax.jws.WebService;
import javax.xml.ws.WebServiceException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@WebService(
        endpointInterface = "com.example.HotelTP.server.service.HotelService",
        targetNamespace   = "http://hotel.example.com/soap",
        serviceName       = "HotelH2Service",
        portName          = "HotelH2Port"
)

public class HotelServiceImpl implements HotelService {

  private static final String HOTEL_ID = "H2";
  private static final String HOTEL_NAME = "Azur Palace";

  // --- agency auth + factors (adaptation de prix par agence)
  private final Map<String,String> agencyPasswords = new HashMap<>();
  private final Map<String,Double> agencyFactors   = new HashMap<>();

  // --- minimal hotel data for H1 only
  private final Address address = new Address(
          "France", "Nice",
          "Promenade des Anglais", "10", "Ruhl",
          43.6959, 7.2710
  );
  private final int stars = 3;

  // inventory
  private final List<Room> rooms  = new ArrayList<>();
  private final Map<String,Integer> stockByRoom = new HashMap<>(); // roomId -> units

  public HotelServiceImpl() {
    // agencies
    agencyPasswords.put("AG1", "secret1");
    agencyPasswords.put("AG2", "secret2");

    agencyFactors.put("AG1", 0.60); //
    agencyFactors.put("AG2", 1.90); //

    // H2 rooms only
    rooms.add(new Room("R1", HOTEL_ID, RoomType.DOUBLE, 2, 100, 6));
    rooms.add(new Room("R2", HOTEL_ID, RoomType.SUITE, 3, 180, 3));

    stockByRoom.put("R1", 5);
    stockByRoom.put("R2", 2);
  }

  private void checkAgency(String agencyId, String pwd) {
    String p = agencyPasswords.get(agencyId);
    if (p == null || !p.equals(pwd)) throw new WebServiceException("Invalid agency credentials");
  }

  private static int nightsBetween(String startISO, String endISO) {
    LocalDate s = LocalDate.parse(startISO);
    LocalDate e = LocalDate.parse(endISO);
    int n = (int) ChronoUnit.DAYS.between(s, e);
    return Math.max(n, 1);
  }

  @Override
  public List<HotelOffer> checkAvailability(String agencyId, String password, String startISO, String endISO, int persons) {
    if (agencyId == null || password == null || startISO == null || endISO == null)
      throw new WebServiceException("Missing params");
    checkAgency(agencyId, password);

    int nights = nightsBetween(startISO, endISO);
    double agencyFactor = agencyFactors.getOrDefault(agencyId, 1.0);

    List<HotelOffer> out = new ArrayList<>();
    for (Room r : rooms) {
      int left = stockByRoom.getOrDefault(r.getId(), 0);
      if (left <= 0) continue;
      if (r.getBeds() < persons) continue;

      double perNight = r.getPricePerNight() * r.getType().factor() * agencyFactor;
      double total    = perNight * nights;

      HotelOffer o = new HotelOffer();
      // offerId embeds hotel id + room id + dates
      o.setOfferId(HOTEL_ID + "-" + r.getId() + "-" + startISO + "-" + endISO);
      o.setHotelId(HOTEL_ID);
      o.setHotelName(HOTEL_NAME);
      o.setStars(stars);

      // address (optional but useful for agency filters)
      o.setCountry(address.getCountry());
      o.setCity(address.getCity());
      o.setStreet(address.getStreet());
      o.setNumber(address.getNumber());
      o.setPlaceName(address.getPlaceName());
      o.setLatitude(address.getLatitude());
      o.setLongitude(address.getLongitude());

      o.setRoomId(r.getId());
      o.setRoomType(r.getType());
      o.setBeds(r.getBeds());
      o.setStart(startISO);
      o.setEnd(endISO);
      o.setPricePerNight(perNight);
      o.setTotalPrice(total);
      o.setAvailableUnits(left);

      out.add(o);
    }
    return out;
  }

  @Override
  public String book(String agencyId, String login, String password, String offerId, Client mainGuest) {
    if (agencyId == null || login == null || password == null || offerId == null)
      throw new WebServiceException("Missing params");
    checkAgency(agencyId, password);

    String[] parts = offerId.split("-");
    if (parts.length < 4 || !HOTEL_ID.equals(parts[0])) return "ERROR: Unknown offer";
    String roomId = parts[1];

    int left = stockByRoom.getOrDefault(roomId, 0);
    if (left <= 0) return "ERROR: No availability";

    stockByRoom.put(roomId, left - 1);

    String ref = "CONF-" + HOTEL_ID + "-" + roomId + "-" + (1000 + new Random().nextInt(9000));
    System.out.println("✅ Booking confirmed by " + agencyId + " for client " + mainGuest.getName() + " → " + ref);
    return ref;
  }

}
