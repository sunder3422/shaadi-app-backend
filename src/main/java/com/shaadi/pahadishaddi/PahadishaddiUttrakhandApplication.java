package com.shaadi.pahadishaddi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
		org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class,
		org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class
})
public class PahadishaddiUttrakhandApplication {

	public static void main(String[] args) {
		SpringApplication.run(PahadishaddiUttrakhandApplication.class, args);
	}

}
