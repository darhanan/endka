package com.jobescape.carrental.utils;

import com.jobescape.carrental.exception.InvalidInputException;

import java.time.LocalDate;

public final class DateRules {
  private DateRules() {}

  public static void validateRentalDates(LocalDate start, LocalDate end) {
    if (start == null || end == null) throw new InvalidInputException("startDate and endDate are required");
    if (end.isBefore(start)) throw new InvalidInputException("endDate must be after startDate");
    if (start.isBefore(LocalDate.now())) throw new InvalidInputException("startDate cannot be in the past");
  }

  public static long daysInclusive(LocalDate start, LocalDate end) {
    // rental charged by day, minimum 1 day
    long days = java.time.temporal.ChronoUnit.DAYS.between(start, end) + 1;
    return Math.max(1, days);
  }
}
