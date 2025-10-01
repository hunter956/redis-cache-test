package com.redies.chche;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ChcheApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChcheApplication.class, args);
	}

}
