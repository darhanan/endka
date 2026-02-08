package com.jobescape.carrental.controller;

import com.jobescape.carrental.dto.VehicleCreateRequest;
import com.jobescape.carrental.dto.VehicleUpdateRequest;
import com.jobescape.carrental.model.Vehicle;
import com.jobescape.carrental.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
  private final VehicleService service;

  public VehicleController(VehicleService service) {
    this.service = service;
  }

  @GetMapping
  public List<Vehicle> list() { return service.findAll(); }

  @GetMapping("/{id}")
  public Vehicle get(@PathVariable long id) { return service.findById(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Vehicle create(@Valid @RequestBody VehicleCreateRequest req) { return service.create(req); }

  @PutMapping("/{id}")
  public Vehicle update(@PathVariable long id, @Valid @RequestBody VehicleUpdateRequest req) {
    return service.update(id, req);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable long id) { service.delete(id); }
}
