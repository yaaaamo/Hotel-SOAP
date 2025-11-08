package com.example.HotelTP.server.model;

public class Room {
  private String id;
  private String hotelId;
  private int beds;
  private double pricePerNight;

  private int availableUnits;

  public Room(String id, String hotelId, int beds, double pricePerNight, int availableUnits) {
    this.id = id;
    this.hotelId = hotelId;
    this.beds = beds;
    this.pricePerNight = pricePerNight;
    this.availableUnits = availableUnits;
  }

  public Room(){}

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }


  public int getAvailableUnits() {
    return availableUnits;
  }

  public void setAvailableUnits(int availableUnits) {
    this.availableUnits = availableUnits;
  }

  public double getPricePerNight() {
    return pricePerNight;
  }

  public void setPricePerNight(double pricePerNight) {
    this.pricePerNight = pricePerNight;
  }

  public int getBeds() {
    return beds;
  }

  public void setBeds(int beds) {
    this.beds = beds;
  }

  public String getHotelId() {
    return hotelId;
  }

  public void setHotelId(String hotelId) {
    this.hotelId = hotelId;
  }
}
