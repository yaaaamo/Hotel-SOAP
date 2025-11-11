
package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.*;

import javax.jws.WebService;
import javax.xml.ws.WebServiceException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.regex.*;

@WebService(
        endpointInterface = "com.example.HotelTP.server.service.HotelService",
        targetNamespace   = "http://hotel.example.com/soap",
        serviceName       = "HotelH1Service",
        portName          = "HotelH1Port"
)
public class HotelServiceImpl implements HotelService {

  private final String hotelId;
  private final String hotelName;

  private final Map<String, List<AvailabilityWindow>> calendar = new HashMap<>();
  private final Map<String,String> agencyPasswords = new HashMap<>();
  private final Map<String,Double> agencyFactors   = new HashMap<>();

  private final Address address = new Address("France","Montpellier",
          "Rue de la Loge","42","Écusson",43.6108,3.8767);
  private final int stars = 4;

  private final List<Room> rooms  = new ArrayList<>();
  private final Map<String,Integer> stockByRoom = new HashMap<>();

  // ✅ JAX-WS requires a public no-arg ctor. We also read VM options here.
  public HotelServiceImpl() {
    this.hotelId   = System.getProperty("hotel.id", "H1");
    this.hotelName = System.getProperty("hotel.name", "Grand Occitanie");

    agencyPasswords.put("AG1", "secret1");
    agencyPasswords.put("AG2", "secret2");
    agencyFactors.put("AG1", 0.95);
    agencyFactors.put("AG2", 1.10);

    // Use instance hotelId so the same class can represent H1/H2/...
    rooms.add(new Room("R1", hotelId, RoomType.DOUBLE, 2, 120, 5));
    rooms.add(new Room("R2", hotelId, RoomType.FAMILY, 4, 180, 2));

    calendar.put("R1", new ArrayList<>(Arrays.asList(
            new AvailabilityWindow(LocalDate.of(2025,12,1), LocalDate.of(2025,12,10), 5)
    )));
    calendar.put("R2", new ArrayList<>(Arrays.asList(
            new AvailabilityWindow(LocalDate.of(2025,12,1), LocalDate.of(2025,12,5), 2)
    )));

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
  private static boolean covers(LocalDate winStart, LocalDate winEnd,
                                LocalDate reqStart, LocalDate reqEnd) {
    // cover if [winStart,winEnd) ⊇ [reqStart,reqEnd)
    return !winStart.isAfter(reqStart) && !winEnd.isBefore(reqEnd);
  }

  private int unitsAvailableFor(String roomId, LocalDate reqStart, LocalDate reqEnd) {
    int units = 0;
    for (AvailabilityWindow w : calendar.getOrDefault(roomId, Collections.emptyList())) {
      if (covers(w.getStart(), w.getEnd(), reqStart, reqEnd)) {
        units += w.getUnits();
      }
    }
    return units;
  }


  @Override
  public List<AvailabilityOffer> checkAvailability(
          String agencyId, String password, String startISO, String endISO, int persons
  ) {
    if (agencyId == null || password == null || startISO == null || endISO == null)
      throw new WebServiceException("Missing params");
    checkAgency(agencyId, password);

    // parse dates once
    LocalDate s, e;
    try {
      s = LocalDate.parse(startISO);
      e = LocalDate.parse(endISO);
    } catch (Exception ex) {
      throw new WebServiceException("Bad date format. Use yyyy-MM-dd");
    }
    int nights = Math.max(1, (int) ChronoUnit.DAYS.between(s, e));
    double agencyFactor = agencyFactors.getOrDefault(agencyId, 1.0);

    List<AvailabilityOffer> out = new ArrayList<>();
    for (Room r : rooms) {
      // capacity: room must fit the group
      if (r.getBeds() < persons) continue;


      int left = unitsAvailableFor(r.getId(), s, e);
      if (left <= 0) continue;

      // price (apply room type factor + agency factor)
      double perNight = r.getPricePerNight() * r.getType().factor() * agencyFactor;
      double total    = perNight * nights;

      // minimal offer (exactly what the spec asks)
      AvailabilityOffer o = new AvailabilityOffer();
      o.setOfferId(hotelId + "-" + r.getId() + "-" + startISO + "-" + endISO); // ⬅️ use instance id
      o.setRoomType(r.getType());
      o.setBeds(r.getBeds());
      o.setStart(startISO);
      o.setEnd(endISO);
      o.setPrice(total);

      out.add(o);
    }
    return out;
  }

  @Override
  public String book(String agencyId, String login, String password, String offerId, Client mainGuest) {
    if (agencyId == null || login == null || password == null || offerId == null)
      throw new WebServiceException("Missing params");
    checkAgency(agencyId, password);

    // Expect: H1-R2-YYYY-MM-DD-YYYY-MM-DD
    Pattern p = Pattern.compile("^([A-Z0-9]+)-([A-Z0-9]+)-(\\d{4}-\\d{2}-\\d{2})-(\\d{4}-\\d{2}-\\d{2})$");
    Matcher m = p.matcher(offerId);
    if (!m.matches()) return "ERROR: Malformed offerId";

    String hotel = m.group(1);
    String roomId = m.group(2);
    LocalDate s = LocalDate.parse(m.group(3));
    LocalDate e = LocalDate.parse(m.group(4));

    if (!hotelId.equals(hotel)) return "ERROR: Unknown offer";

    // ensure units available for that exact range (date-based)
    if (unitsAvailableFor(roomId, s, e) <= 0) return "ERROR: No availability";

    // decrement units in the covering window
    List<AvailabilityWindow> wins = calendar.getOrDefault(roomId, Collections.emptyList());
    for (AvailabilityWindow w : wins) {
      if (!w.getStart().isAfter(s) && !w.getEnd().isBefore(e) && w.getUnits() > 0) {
        w.setUnits(w.getUnits() - 1);
        break;
      }
    }

    String ref = "CONF-" + hotelId + "-" + roomId + "-" + (1000 + new Random().nextInt(9000));
    System.out.println("✅ Booking confirmed for " + hotelName + " (" + hotelId + ") by " + agencyId
            + " for client " + mainGuest.getName() + " → " + ref);

    return ref;
  }

}
