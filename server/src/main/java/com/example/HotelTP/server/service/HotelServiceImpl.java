package com.example.HotelTP.server.service;

import com.example.HotelTP.server.model.*;

import javax.jws.WebService;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


@WebService(endpointInterface = "com.example.HotelTP.server.service.HotelService")

public class HotelServiceImpl implements HotelService {

  private final List<Hotel> hotels = new ArrayList<>();
  private final List<Room>  rooms  = new ArrayList<>();
  private final List<Reservation> reservations = new ArrayList<>();

  public HotelServiceImpl() {
    hotels.add(new Hotel("H1","Grand Occitanie",4,
            new Address("France","Montpellier","Rue de la Loge","42","Écusson",43.6108,3.8767)));
    hotels.add(new Hotel("H2","Azur Palace",3,
            new Address("France","Nice","Promenade des Anglais","10","Ruhl",43.6959,7.2710)));
    hotels.add(new Hotel("H3","Vert Bois Star",5,
            new Address("France","Montpellier","1579 route de mende","3169","vert bois",69.6108,3.8767)));
    rooms.add(new Room("R1", "H1", RoomType.DOUBLE, 2, 120, 5));
    rooms.add(new Room("R2", "H1", RoomType.FAMILY, 4, 180, 2));
    rooms.add(new Room("R3", "H2", RoomType.SUITE,  2,  90, 3));
    rooms.add(new Room("R4", "H3", RoomType.DOUBLE,  2,  100, 3));
    rooms.add(new Room("R5", "H3", RoomType.FAMILY,  4,  150, 3));

  }

  private boolean isRoomAvailable(String roomId) {
    for (Room r : rooms) {
      if (r.getId().equals(roomId)) {
        return r.getAvailableUnits() > 0;
      }
    }
    return false;
  }


  @Override
  public List<HotelOffer> search(String city, String checkInISO, String checkOutISO,
                                 int adults, int children, int roomsCount,
                                 double minPrice, double maxPrice, int minStars) {

    if (city == null || checkInISO == null || checkOutISO == null) {
      throw new javax.xml.ws.WebServiceException("Missing required parameters: city, checkIn, checkOut");
    }
    java.time.LocalDate in, out;
    try {
      in  = java.time.LocalDate.parse(checkInISO);
      out = java.time.LocalDate.parse(checkOutISO);
    } catch (Exception e) {
      throw new javax.xml.ws.WebServiceException("Bad date format. Use yyyy-MM-dd");
    }

    int nights  = Math.max(1, (int) java.time.temporal.ChronoUnit.DAYS.between(in, out));
    int persons = adults + children;

    List<HotelOffer> offers = new ArrayList<>();

    for (Hotel h : hotels) {
      if (!h.getAddress().getCity().equalsIgnoreCase(city)) continue;
      if (h.getStars() < minStars) continue;

      for (Room r : rooms) {
        if (!r.getHotelId().equals(h.getId())) continue;
        if (r.getBeds() * roomsCount < persons) continue;
        if (r.getAvailableUnits() < roomsCount) continue;

        double base = r.getPricePerNight();
        double effective = base * r.getType().factor();

        if (effective < minPrice || effective > maxPrice) continue;

        HotelOffer o = new HotelOffer();
        o.setHotelId(h.getId());
        o.setHotelName(h.getName());
        o.setStars(h.getStars());


        Address a = h.getAddress();
        o.setCountry(a.getCountry());
        o.setCity(a.getCity());
        o.setStreet(a.getStreet());
        o.setNumber(a.getNumber());
        o.setPlaceName(a.getPlaceName());
        o.setLatitude(a.getLatitude());
        o.setLongitude(a.getLongitude());


        o.setRoomId(r.getId());
        o.setRoomType(r.getType());
        o.setBeds(r.getBeds());
        o.setAvailableUnits(r.getAvailableUnits());


        o.setBasePricePerNight(base);
        o.setPricePerNight(effective);
        o.setRoomsRequested(roomsCount);
        o.setNights(nights);
        o.setTotalPrice(effective * roomsCount * nights);

        offers.add(o);
        break;
      }
    }
    return offers;
  }



  @Override
  public String reserve(String hotelId, String roomId, int quantity,
                        String clientName, String startISO, String endISO) {

    System.out.println("[LOG] Reserve request received:");
    System.out.println("  → hotelId = " + hotelId);
    System.out.println("  → roomId = " + roomId);
    System.out.println("  → quantity = " + quantity);
    System.out.println("  → clientName = " + clientName);
    System.out.println("  → start = " + startISO);
    System.out.println("  → end = " + endISO);

    Room room = null;
    for (Room r : rooms) {
      if (r.getId().equals(roomId) && r.getHotelId().equals(hotelId)) {
        room = r;
        break;
      }
    }

    if (room == null) {
      System.out.println("⚠️ Room not found.");
      return "ERROR: Unknown room";
    }

    if (quantity <= 0) {
      System.out.println("⚠️ Invalid quantity.");
      return "ERROR: Quantity must be >= 1";
    }

    if (room.getAvailableUnits() < quantity) {
      System.out.println("❌ Not enough availability (left=" + room.getAvailableUnits() + ")");
      return "ERROR: Not enough availability (left=" + room.getAvailableUnits() + ")";
    }


    double basePrice = room.getPricePerNight();
    double effectivePrice = basePrice * room.getType().factor();   // apply type multiplier
    double totalPrice = effectivePrice * quantity;


    room.setAvailableUnits(room.getAvailableUnits() - quantity);
    String ref = "CONF-" + hotelId + "-" + roomId + "-" + quantity + "-" + (1000 + new Random().nextInt(9000));

    reservations.add(new Reservation(ref, hotelId, roomId, clientName, null, null,
            totalPrice, true));

    System.out.println("✅ Reservation successful!");
    System.out.println("   → RoomType: " + room.getType());
    System.out.println("   → Base price/night: " + basePrice);
    System.out.println("   → Effective price/night: " + effectivePrice);
    System.out.println("   → Total price: " + totalPrice);
    System.out.println("   → Reference: " + ref);

    return ref;
  }


}
