package com.jobescape.carrental.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

/** Shared base for domain entities. */
@MappedSuperclass
public abstract class BaseEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;

  protected BaseEntity() {}

  protected BaseEntity(String name) {
    this.name = name;
  }

  public Long getId() { return id; }

  public String getName() { return name; }

  public void setName(String name) { this.name = name; }
}
