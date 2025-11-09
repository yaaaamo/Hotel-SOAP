package com.example.HotelTP.server.model;

public class Room {
  private String id;
  private String hotelId;
  private RoomType type;
  private int beds;
  private double pricePerNight;
  private int availableUnits;

  public Room() {}

  public Room(String id, String hotelId, RoomType type, int beds, double pricePerNight, int availableUnits) {
    this.id = id;
    this.hotelId = hotelId;
    this.type = type;
    this.beds = beds;
    this.pricePerNight = pricePerNight;
    this.availableUnits = availableUnits;
  }

  public String getId() { return id; }
  public String getHotelId() { return hotelId; }
  public RoomType getType() { return type; }
  public int getBeds() { return beds; }
  public double getPricePerNight() { return pricePerNight; }
  public int getAvailableUnits() { return availableUnits; }

  public void setId(String id) { this.id = id; }
  public void setHotelId(String hotelId) { this.hotelId = hotelId; }
  public void setType(RoomType type) { this.type = type; }
  public void setBeds(int beds) { this.beds = beds; }
  public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }
  public void setAvailableUnits(int availableUnits) { this.availableUnits = availableUnits; }
}
