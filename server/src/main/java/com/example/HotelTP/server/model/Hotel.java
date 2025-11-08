package com.example.HotelTP.server.model;

public class Hotel {
  private String id;
  private String name;
  private int stars;
  private Address address;


  public Hotel() {}

  public Hotel(String id, String name, int stars, Address address) {
    this.id = id; this.name = name; this.stars = stars; this.address = address;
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

  public void setId(String id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Address getAddress() {
    return address;
  }

  public void setAddress(Address address) {
    this.address = address;
  }

  public void setStars(int stars) {
    this.stars = stars;
  }

}
