package com.jobescape.carrental.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class RentalCreateRequest {
  @NotNull
  private Long vehicleId;

  @NotNull
  private Long customerId;

  @NotNull
  private LocalDate startDate;

  @NotNull
  private LocalDate endDate;

  private String notes;

  public Long getVehicleId() { return vehicleId; }
  public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }

  public Long getCustomerId() { return customerId; }
  public void setCustomerId(Long customerId) { this.customerId = customerId; }

  public LocalDate getStartDate() { return startDate; }
  public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

  public LocalDate getEndDate() { return endDate; }
  public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

  public String getNotes() { return notes; }
  public void setNotes(String notes) { this.notes = notes; }
}
