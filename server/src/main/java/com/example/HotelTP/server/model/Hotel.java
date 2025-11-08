package com.example.HotelTP.server.model;

public class Hotel {
  private String id;
  private String name;
  private String city;
  private int stars;
  private double pricePerNight;

  public Hotel() {}

  public Hotel(String id, String name, String city, int stars, double pricePerNight) {
    this.id = id;
    this.name = name;
    this.city = city;
    this.stars = stars;
    this.pricePerNight = pricePerNight;
  }

  public String getCity() {
    return city;
  }

  public int getStars() {
    return stars;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public double getPricePerNight() {
    return pricePerNight;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public void setStars(int stars) {
    this.stars = stars;
  }

  public void setPricePerNight(double pricePerNight) {
    this.pricePerNight = pricePerNight;
  }
}
