package com.example.HotelTP.agency.model;


public class AgencyOffer{

  private String offerId;     // H1-R1-YYYY-MM-DD-YYYY-MM-DD
  private String hotelId;     // e.g. "H1"
  private String hotelName;   // e.g. "Grand Occitanie"
  private int beds;
  private String roomType;    // textual, e.g. "DOUBLE", "FAMILY"
  private String start;
  private String end;
  private double total;       // total price for stay

  public AgencyOffer() {}

  public String getOfferId() { return offerId; }
  public void setOfferId(String offerId) { this.offerId = offerId; }

  public String getHotelId() { return hotelId; }
  public void setHotelId(String hotelId) { this.hotelId = hotelId; }

  public String getHotelName() { return hotelName; }
  public void setHotelName(String hotelName) { this.hotelName = hotelName; }

  public int getBeds() { return beds; }
  public void setBeds(int beds) { this.beds = beds; }

  public String getRoomType() { return roomType; }
  public void setRoomType(String roomType) { this.roomType = roomType; }

  public String getStart() { return start; }
  public void setStart(String start) { this.start = start; }

  public String getEnd() { return end; }
  public void setEnd(String end) { this.end = end; }

  public double getTotal() { return total; }
  public void setTotal(double total) { this.total = total; }

  @Override
  public String toString() {
    return "[" + hotelId + "] " + roomType + " (" + beds + " pers) "
            + start + " → " + end + " : " + total + "€";
  }
}

