package com.jsp.book;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.jsp.book.repository")
public class BookMyTicketApplication {
	public static void main(String[] args) {
		SpringApplication.run(BookMyTicketApplication.class, args);
	}
}