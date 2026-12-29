package com.lionel.library_management_v1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAwareImpl")
public class LibraryManagementV1Application {
	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementV1Application.class, args);
	}
}