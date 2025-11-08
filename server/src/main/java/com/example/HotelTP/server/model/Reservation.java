package com.example.HotelTP.server.model;

public class Reservation {
  private String hotelId;
  private String clientName;
  private String creditCard;
  private boolean confirmed;

  public String getClientName() {
    return clientName;
  }

  public String getCreditCard() {
    return creditCard;
  }

  public boolean isConfirmed() {
    return confirmed;
  }

  public String getHotelId() {
    return hotelId;
  }

  public void setHotelId(String hotelId) {
    this.hotelId = hotelId;
  }

  public void setClientName(String clientName) {
    this.clientName = clientName;
  }

  public void setCreditCard(String creditCard) {
    this.creditCard = creditCard;
  }

  public void setConfirmed(boolean confirmed) {
    this.confirmed = confirmed;
  }
}
