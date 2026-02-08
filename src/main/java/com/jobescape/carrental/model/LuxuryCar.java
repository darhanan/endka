package com.jobescape.carrental.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/** Concrete subtype (created by VehicleFactory). */
@Entity
@DiscriminatorValue("LUXURY")
public class LuxuryCar extends Vehicle {
  public LuxuryCar() {}

  public LuxuryCar(String name, String plateNumber, double dailyRate, boolean active) {
    super(name, plateNumber, dailyRate, active);
  }
}
