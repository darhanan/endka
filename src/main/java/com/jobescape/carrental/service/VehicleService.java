package com.jobescape.carrental.service;

import com.jobescape.carrental.dto.VehicleCreateRequest;
import com.jobescape.carrental.dto.VehicleType;
import com.jobescape.carrental.dto.VehicleUpdateRequest;
import com.jobescape.carrental.exception.DuplicateResourceException;
import com.jobescape.carrental.exception.ResourceNotFoundException;
import com.jobescape.carrental.model.Vehicle;
import com.jobescape.carrental.patterns.LoggingService;
import com.jobescape.carrental.patterns.VehicleFactory;
import com.jobescape.carrental.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VehicleService {
  private final VehicleRepository repo;
  private final LoggingService log = LoggingService.getInstance();

  public VehicleService(VehicleRepository repo) {
    this.repo = repo;
  }

  public List<Vehicle> findAll() { return repo.findAll(); }

  public Vehicle findById(long id) {
    return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: id=" + id));
  }

  @Transactional
  public Vehicle create(VehicleCreateRequest req) {
    if (repo.existsByPlateNumber(req.getPlateNumber())) {
      throw new DuplicateResourceException("Vehicle with plateNumber already exists: " + req.getPlateNumber());
    }
    Vehicle vehicle = VehicleFactory.create(
        req.getType() == null ? VehicleType.ECONOMY : req.getType(),
        req.getName(),
        req.getPlateNumber(),
        req.getDailyRate(),
        req.isActive()
    );
    log.info("Created vehicle via Factory: " + vehicle.getPlateNumber());
    return repo.save(vehicle);
  }

  @Transactional
  public Vehicle update(long id, VehicleUpdateRequest req) {
    Vehicle v = findById(id);

    // ensure plate uniqueness if changed
    if (!v.getPlateNumber().equals(req.getPlateNumber()) && repo.existsByPlateNumber(req.getPlateNumber())) {
      throw new DuplicateResourceException("Vehicle with plateNumber already exists: " + req.getPlateNumber());
    }

    v.setName(req.getName());
    v.setPlateNumber(req.getPlateNumber());
    v.setDailyRate(req.getDailyRate());
    v.setActive(req.isActive());
    return repo.save(v);
  }

  @Transactional
  public void delete(long id) {
    Vehicle v = findById(id);
    repo.delete(v);
  }
}
