package com.example.HotelTP.server.model;

import java.time.LocalDate;

public class AvailabilityWindow {
  private LocalDate start;   // inclusive
  private LocalDate end;     // exclusive
  private int units;         // how many rooms available in this window

  public AvailabilityWindow() {}
  public AvailabilityWindow(LocalDate start, LocalDate end, int units) {
    this.start = start; this.end = end; this.units = units;
  }
  public LocalDate getStart() { return start; }
  public LocalDate getEnd()   { return end; }
  public int getUnits()       { return units; }
  public void setStart(LocalDate start) { this.start = start; }
  public void setEnd(LocalDate end)     { this.end = end; }
  public void setUnits(int units)       { this.units = units; }
}
