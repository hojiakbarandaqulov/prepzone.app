package org.example.service;

import lombok.AllArgsConstructor;
import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
public interface FlywayStarterService  extends CommandLineRunner {
    void run(String... args) throws Exception;
}
