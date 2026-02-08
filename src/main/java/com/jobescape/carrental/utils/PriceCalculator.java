package com.jobescape.carrental.utils;

import com.jobescape.carrental.model.Vehicle;

import java.time.LocalDate;

public final class PriceCalculator {
  private PriceCalculator() {}

  public static double calculateTotal(Vehicle vehicle, LocalDate start, LocalDate end) {
    if (vehicle == null || start == null || end == null) return 0.0;
    long days = DateRules.daysInclusive(start, end);
    return days * vehicle.getDailyRate();
  }
}
