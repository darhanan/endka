package com.jobescape.carrental.patterns;

import java.time.Instant;

/** Singleton Pattern: simple logger service. */
public final class LoggingService {
  private static final LoggingService INSTANCE = new LoggingService();

  private LoggingService() {}

  public static LoggingService getInstance() { return INSTANCE; }

  public void info(String msg) {
    System.out.println(Instant.now() + " [INFO] " + msg);
  }

  public void warn(String msg) {
    System.out.println(Instant.now() + " [WARN] " + msg);
  }

  public void error(String msg) {
    System.err.println(Instant.now() + " [ERROR] " + msg);
  }
}
