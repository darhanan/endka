package com.jobescape.carrental.patterns;

import com.jobescape.carrental.dto.VehicleType;
import com.jobescape.carrental.model.EconomyCar;
import com.jobescape.carrental.model.LuxuryCar;
import com.jobescape.carrental.model.Vehicle;

/**
 * Factory Pattern: creates concrete subclasses of Vehicle (abstract base).
 * Easy to extend: add a new subtype + case here.
 */
public final class VehicleFactory {
  private VehicleFactory() {}

  public static Vehicle create(VehicleType type, String name, String plateNumber, double dailyRate, boolean active) {
    return switch (type) {
      case ECONOMY -> new EconomyCar(name, plateNumber, dailyRate, active);
      case LUXURY -> new LuxuryCar(name, plateNumber, dailyRate, active);
    };
  }
}
