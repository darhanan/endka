package com.jobescape.carrental.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** Concrete subtype (created by VehicleFactory). */
@Entity
@DiscriminatorValue("ECONOMY")
public class EconomyCar extends Vehicle {
  public EconomyCar() {}

  public EconomyCar(String name, String plateNumber, double dailyRate, boolean active) {
    super(name, plateNumber, dailyRate, active);
  }
}
