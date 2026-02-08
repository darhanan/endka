package com.jobescape.carrental.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Abstract base entity for cars (Factory creates concrete subclasses).
 */
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "vehicle_type")
public abstract class Vehicle extends BaseEntity {

  @NotBlank
  @Column(unique = true, nullable = false)
  private String plateNumber;

  @Min(0)
  private double dailyRate;

  private boolean active = true;

  protected Vehicle() {}

  protected Vehicle(String name, String plateNumber, double dailyRate, boolean active) {
    super(name);
    this.plateNumber = plateNumber;
    this.dailyRate = dailyRate;
    this.active = active;
  }

  public String getPlateNumber() { return plateNumber; }

  public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }

  public double getDailyRate() { return dailyRate; }

  public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }

  public boolean isActive() { return active; }

  public void setActive(boolean active) { this.active = active; }
}
