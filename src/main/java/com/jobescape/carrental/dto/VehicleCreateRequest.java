package com.jobescape.carrental.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VehicleCreateRequest {
  @NotNull
  private VehicleType type;

  @NotBlank
  private String name;

  @NotBlank
  private String plateNumber;

  @Min(0)
  private double dailyRate;

  private boolean active = true;

  public VehicleType getType() { return type; }
  public void setType(VehicleType type) { this.type = type; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getPlateNumber() { return plateNumber; }
  public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }

  public double getDailyRate() { return dailyRate; }
  public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }

  public boolean isActive() { return active; }
  public void setActive(boolean active) { this.active = active; }
}
