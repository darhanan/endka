package com.jobescape.carrental.service;

import com.jobescape.carrental.dto.RentalCreateRequest;
import com.jobescape.carrental.exception.InvalidInputException;
import com.jobescape.carrental.exception.ResourceNotFoundException;
import com.jobescape.carrental.model.Customer;
import com.jobescape.carrental.model.Rental;
import com.jobescape.carrental.model.RentalStatus;
import com.jobescape.carrental.model.Vehicle;
import com.jobescape.carrental.patterns.LoggingService;
import com.jobescape.carrental.patterns.RentalBuilder;
import com.jobescape.carrental.repository.CustomerRepository;
import com.jobescape.carrental.repository.RentalRepository;
import com.jobescape.carrental.repository.VehicleRepository;
import com.jobescape.carrental.utils.DatabaseConfigManager;
import com.jobescape.carrental.utils.DateRules;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class RentalService {
  private final RentalRepository rentals;
  private final VehicleRepository vehicles;
  private final CustomerRepository customers;

  private final LoggingService log = LoggingService.getInstance();

  public RentalService(RentalRepository rentals, VehicleRepository vehicles, CustomerRepository customers) {
    this.rentals = rentals;
    this.vehicles = vehicles;
    this.customers = customers;

    // Touch Singleton DB config manager (requirement) + log it.
    DatabaseConfigManager db = DatabaseConfigManager.getInstance();
    log.info("DB config loaded (Singleton): url=" + db.getUrl() + ", user=" + db.getUsername());
  }

  public List<Rental> findAll() { return rentals.findAll(); }

  public Rental findById(long id) {
    return rentals.findById(id).orElseThrow(() -> new ResourceNotFoundException("Rental not found: id=" + id));
  }

  public List<Rental> findByStatus(RentalStatus status) { return rentals.findByStatus(status); }

  @Transactional
  public Rental create(RentalCreateRequest req) {
    LocalDate start = req.getStartDate();
    LocalDate end = req.getEndDate();
    DateRules.validateRentalDates(start, end);

    Vehicle vehicle = vehicles.findById(req.getVehicleId())
        .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: id=" + req.getVehicleId()));
    if (!vehicle.isActive()) throw new InvalidInputException("Vehicle is not active");

    Customer customer = customers.findById(req.getCustomerId())
        .orElseThrow(() -> new ResourceNotFoundException("Customer not found: id=" + req.getCustomerId()));

    ensureNoOverlap(vehicle.getId(), start, end);

    Rental rental = RentalBuilder.builder()
        .vehicle(vehicle)
        .customer(customer)
        .startDate(start)
        .endDate(end)
        .notes(req.getNotes())
        .build();

    log.info("Created rental via Builder: vehicle=" + vehicle.getPlateNumber() + ", customer=" + customer.getEmail());
    return rentals.save(rental);
  }

  @Transactional
  public Rental updateStatus(long id, RentalStatus status) {
    Rental r = findById(id);
    r.setStatus(status);
    return rentals.save(r);
  }

  @Transactional
  public void delete(long id) {
    Rental r = findById(id);
    rentals.delete(r);
  }

  private void ensureNoOverlap(Long vehicleId, LocalDate start, LocalDate end) {
    // simple overlap check against RESERVED/ACTIVE rentals
    List<Rental> existing = rentals.findByVehicleId(vehicleId);
    boolean overlaps = existing.stream()
        .filter(r -> r.getStatus() == RentalStatus.RESERVED || r.getStatus() == RentalStatus.ACTIVE)
        .anyMatch(r -> !(end.isBefore(r.getStartDate()) || start.isAfter(r.getEndDate())));
    if (overlaps) throw new InvalidInputException("Vehicle is already booked for selected dates");
  }
}
