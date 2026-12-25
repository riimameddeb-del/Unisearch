
package com.unisearch.unisearch_backend;

import com.unisearch.unisearch_backend.entity.AppUser;
import com.unisearch.unisearch_backend.service.IAppUserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class UnisearchBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				UnisearchBackendApplication.class, args);
	}


}
