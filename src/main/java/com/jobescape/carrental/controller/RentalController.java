package com.jobescape.carrental.controller;

import com.jobescape.carrental.dto.RentalCreateRequest;
import com.jobescape.carrental.dto.RentalStatusUpdateRequest;
import com.jobescape.carrental.model.Rental;
import com.jobescape.carrental.model.RentalStatus;
import com.jobescape.carrental.service.RentalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {
  private final RentalService service;

  public RentalController(RentalService service) {
    this.service = service;
  }

  @GetMapping
  public List<Rental> list(@RequestParam(required = false) RentalStatus status) {
    return status == null ? service.findAll() : service.findByStatus(status);
  }

  @GetMapping("/{id}")
  public Rental get(@PathVariable long id) { return service.findById(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Rental create(@Valid @RequestBody RentalCreateRequest req) { return service.create(req); }

  @PatchMapping("/{id}/status")
  public Rental updateStatus(@PathVariable long id, @Valid @RequestBody RentalStatusUpdateRequest req) {
    return service.updateStatus(id, req.getStatus());
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable long id) { service.delete(id); }
}
