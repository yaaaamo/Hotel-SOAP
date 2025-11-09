package com.example.HotelTP.server.model;

public class AvailabilityOffer {
  private String offerId;       // unique offer reference
  private RoomType roomType;    // e.g., DOUBLE, FAMILY
  private int beds;             // number of beds
  private String start;         // start date
  private String end;           // end date
  private double price;         // total price for the stay

  public AvailabilityOffer() {}

  public String getOfferId() { return offerId; }
  public void setOfferId(String offerId) { this.offerId = offerId; }

  public RoomType getRoomType() { return roomType; }
  public void setRoomType(RoomType roomType) { this.roomType = roomType; }

  public int getBeds() { return beds; }
  public void setBeds(int beds) { this.beds = beds; }

  public String getStart() { return start; }
  public void setStart(String start) { this.start = start; }

  public String getEnd() { return end; }
  public void setEnd(String end) { this.end = end; }

  public double getPrice() { return price; }
  public void setPrice(double price) { this.price = price; }
}
