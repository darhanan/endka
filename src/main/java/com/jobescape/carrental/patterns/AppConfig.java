package com.jobescape.carrental.patterns;

/**
 * Singleton Pattern: application configuration holder.
 * (Separate from Spring's own singleton beans to show the explicit pattern.)
 */
public final class AppConfig {
  private static volatile AppConfig instance;

  private final String defaultCurrency;
  private final double taxRate;

  private AppConfig() {
    this.defaultCurrency = System.getProperty("app.currency", "KZT");
    this.taxRate = Double.parseDouble(System.getProperty("app.taxRate", "0.0"));
  }

  public static AppConfig getInstance() {
    if (instance == null) {
      synchronized (AppConfig.class) {
        if (instance == null) instance = new AppConfig();
      }
    }
    return instance;
  }

  public String getDefaultCurrency() { return defaultCurrency; }
  public double getTaxRate() { return taxRate; }
}
