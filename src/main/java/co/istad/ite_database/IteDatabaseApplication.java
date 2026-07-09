package co.istad.ite_database;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class IteDatabaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(IteDatabaseApplication.class, args);
	}

}
