package io.github.tolnaitamas.fantasybasketball;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * The main entry point and configuration class for the Fantasy Basketball application.
 * This class triggers the Spring Boot autoconfiguration mechanism, performs
 * component scanning, and enables the scheduling of background tasks (such as
 * daily stat updates or matchup processing).
 */
@SpringBootApplication
@EnableScheduling
public class FantasyBasketballBackendApplication {

	/**
	 * The standard Java main method that serves as the starting point for
	 * the application execution.
	 * * @param args command-line arguments passed to the application at startup
	 */
	public static void main(String[] args) {
		SpringApplication.run(FantasyBasketballBackendApplication.class, args);
	}

}