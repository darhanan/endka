package com.jobescape.carrental.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/** Rental contract (built via Builder pattern). */
@Entity
public class Rental extends BaseEntity {

  @ManyToOne(optional = false, fetch = FetchType.EAGER)
  @JoinColumn(name = "vehicle_id")
  @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
  private Vehicle vehicle;

  @ManyToOne(optional = false, fetch = FetchType.EAGER)
  @JoinColumn(name = "customer_id")
  @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
  private Customer customer;

  @NotNull
  private LocalDate startDate;

  @NotNull
  private LocalDate endDate;

  @Enumerated(EnumType.STRING)
  private RentalStatus status = RentalStatus.RESERVED;

  private double totalPrice;

  @Column(length = 500)
  private String notes;

  protected Rental() {}

  public Vehicle getVehicle() { return vehicle; }
  public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

  public Customer getCustomer() { return customer; }
  public void setCustomer(Customer customer) { this.customer = customer; }

  public LocalDate getStartDate() { return startDate; }
  public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

  public LocalDate getEndDate() { return endDate; }
  public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

  public RentalStatus getStatus() { return status; }
  public void setStatus(RentalStatus status) { this.status = status; }

  public double getTotalPrice() { return totalPrice; }
  public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

  public String getNotes() { return notes; }
  public void setNotes(String notes) { this.notes = notes; }
}
