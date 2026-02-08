package com.jobescape.carrental.repository;

import com.jobescape.carrental.model.Rental;
import com.jobescape.carrental.model.RentalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {
  List<Rental> findByStatus(RentalStatus status);
  List<Rental> findByCustomerId(Long customerId);
  List<Rental> findByVehicleId(Long vehicleId);
}
