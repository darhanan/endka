package com.jobescape.carrental.utils;

/**
 * Singleton Pattern: DB configuration manager (reads env/properties).
 * In Spring Boot we still use DataSource, but this class demonstrates the pattern
 * and is referenced in services for logging/debug.
 */
public final class DatabaseConfigManager {
  private static volatile DatabaseConfigManager instance;

  private final String url;
  private final String username;

  private DatabaseConfigManager() {
    this.url = System.getProperty("spring.datasource.url", "jdbc:h2:mem:car_rental_db");
    this.username = System.getProperty("spring.datasource.username", "sa");
  }

  public static DatabaseConfigManager getInstance() {
    if (instance == null) {
      synchronized (DatabaseConfigManager.class) {
        if (instance == null) instance = new DatabaseConfigManager();
      }
    }
    return instance;
  }

  public String getUrl() { return url; }
  public String getUsername() { return username; }
}
