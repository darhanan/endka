package com.jobescape.carrental.controller;

import com.jobescape.carrental.dto.CustomerCreateRequest;
import com.jobescape.carrental.dto.CustomerUpdateRequest;
import com.jobescape.carrental.model.Customer;
import com.jobescape.carrental.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerService service;

  public CustomerController(CustomerService service) {
    this.service = service;
  }

  @GetMapping
  public List<Customer> list() { return service.findAll(); }

  @GetMapping("/{id}")
  public Customer get(@PathVariable long id) { return service.findById(id); }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Customer create(@Valid @RequestBody CustomerCreateRequest req) { return service.create(req); }

  @PutMapping("/{id}")
  public Customer update(@PathVariable long id, @Valid @RequestBody CustomerUpdateRequest req) {
    return service.update(id, req);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable long id) { service.delete(id); }
}
