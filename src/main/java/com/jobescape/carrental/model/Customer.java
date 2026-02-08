package com.jobescape.carrental.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Customer domain entity. */
@Entity
public class Customer extends BaseEntity {

  @NotBlank
  private String phone;

  @Email
  @Column(unique = true, nullable = false)
  private String email;

  protected Customer() {}

  public Customer(String name, String email, String phone) {
    super(name);
    this.email = email;
    this.phone = phone;
  }

  public String getPhone() { return phone; }

  public void setPhone(String phone) { this.phone = phone; }

  public String getEmail() { return email; }

  public void setEmail(String email) { this.email = email; }
}
