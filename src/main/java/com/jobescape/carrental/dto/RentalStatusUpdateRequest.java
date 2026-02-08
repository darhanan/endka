package com.jobescape.carrental.dto;

import com.jobescape.carrental.model.RentalStatus;
import jakarta.validation.constraints.NotNull;

public class RentalStatusUpdateRequest {
  @NotNull
  private RentalStatus status;

  public RentalStatus getStatus() { return status; }
  public void setStatus(RentalStatus status) { this.status = status; }
}
