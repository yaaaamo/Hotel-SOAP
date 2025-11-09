package com.example.HotelTP.server.model;

import java.time.LocalDate;

public class Reservation {
  private String id;
  private String hotelId;
  private String roomId;
  private String clientName;
  private LocalDate startDate;
  private LocalDate endDate;
  private double totalPrice;
  private boolean confirmed;

  public String getClientName() {
    return clientName;
  }

  public Reservation(String id, String hotelId, String roomId, String clientName, LocalDate startDate, LocalDate endDate, double totalPrice, boolean confirmed) {
    this.id = id;
    this.hotelId = hotelId;
    this.roomId = roomId;
    this.clientName = clientName;
    this.startDate = startDate;
    this.endDate = endDate;
    this.totalPrice = totalPrice;
    this.confirmed = confirmed;
  }
  public Reservation(){}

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

  public void setConfirmed(boolean confirmed) {
    this.confirmed = confirmed;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getRoomId() {
    return roomId;
  }

  public void setRoomId(String roomId) {
    this.roomId = roomId;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }

  public LocalDate getEndDate() {
    return endDate;
  }

  public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
  }

  public double getTotalPrice() {
    return totalPrice;
  }

  public void setTotalPrice(double totalPrice) {
    this.totalPrice = totalPrice;
  }
}
