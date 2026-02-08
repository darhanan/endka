package com.jobescape.carrental.service;

import com.jobescape.carrental.dto.CustomerCreateRequest;
import com.jobescape.carrental.dto.CustomerUpdateRequest;
import com.jobescape.carrental.exception.DuplicateResourceException;
import com.jobescape.carrental.exception.ResourceNotFoundException;
import com.jobescape.carrental.model.Customer;
import com.jobescape.carrental.patterns.LoggingService;
import com.jobescape.carrental.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {
  private final CustomerRepository repo;
  private final LoggingService log = LoggingService.getInstance();

  public CustomerService(CustomerRepository repo) {
    this.repo = repo;
  }

  public List<Customer> findAll() { return repo.findAll(); }

  public Customer findById(long id) {
    return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found: id=" + id));
  }

  @Transactional
  public Customer create(CustomerCreateRequest req) {
    if (repo.existsByEmail(req.getEmail())) {
      throw new DuplicateResourceException("Customer with email already exists: " + req.getEmail());
    }
    Customer c = new Customer(req.getName(), req.getEmail(), req.getPhone());
    log.info("Created customer: " + c.getEmail());
    return repo.save(c);
  }

  @Transactional
  public Customer update(long id, CustomerUpdateRequest req) {
    Customer c = findById(id);

    if (!c.getEmail().equals(req.getEmail()) && repo.existsByEmail(req.getEmail())) {
      throw new DuplicateResourceException("Customer with email already exists: " + req.getEmail());
    }

    c.setName(req.getName());
    c.setEmail(req.getEmail());
    c.setPhone(req.getPhone());
    return repo.save(c);
  }

  @Transactional
  public void delete(long id) {
    Customer c = findById(id);
    repo.delete(c);
  }
}
