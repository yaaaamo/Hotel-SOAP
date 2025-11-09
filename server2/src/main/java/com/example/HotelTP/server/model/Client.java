package com.example.HotelTP.server.model;

public class Client {
  private String id;
  private String name;
  private String email;
  private String creditCard;

  public Client(String id, String name, String email, String creditCard) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.creditCard = creditCard;
  }

  public Client(){}

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getCreditCard() {
    return creditCard;
  }

  public void setCreditCard(String creditCard) {
    this.creditCard = creditCard;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
