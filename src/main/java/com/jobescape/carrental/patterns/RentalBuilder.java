package com.jobescape.carrental.patterns;

import com.jobescape.carrental.model.Customer;
import com.jobescape.carrental.model.Rental;
import com.jobescape.carrental.model.RentalStatus;
import com.jobescape.carrental.model.Vehicle;
import com.jobescape.carrental.utils.PriceCalculator;

import java.time.LocalDate;

/** Builder Pattern: constructs Rental with optional fields, fluent API. */
public final class RentalBuilder {
  private Vehicle vehicle;
  private Customer customer;
  private LocalDate startDate;
  private LocalDate endDate;
  private RentalStatus status = RentalStatus.RESERVED;
  private String notes;

  public static RentalBuilder builder() {
    return new RentalBuilder();
  }

  public RentalBuilder vehicle(Vehicle vehicle) { this.vehicle = vehicle; return this; }
  public RentalBuilder customer(Customer customer) { this.customer = customer; return this; }
  public RentalBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
  public RentalBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
  public RentalBuilder status(RentalStatus status) { this.status = status; return this; }
  public RentalBuilder notes(String notes) { this.notes = notes; return this; }

  public Rental build() {
    Rental rental = new Rental();
    rental.setName("Rental-" + (vehicle != null ? vehicle.getPlateNumber() : "NA"));
    rental.setVehicle(vehicle);
    rental.setCustomer(customer);
    rental.setStartDate(startDate);
    rental.setEndDate(endDate);
    rental.setStatus(status);
    rental.setNotes(notes);

    // compute price here to keep controllers thin
    rental.setTotalPrice(PriceCalculator.calculateTotal(vehicle, startDate, endDate));

    return rental;
  }
}
