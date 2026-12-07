package com.example.student;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@Slf4j
public class StudentApplication {

	public static void main(String[] args) {
		log.info("Запуск приложения");
		SpringApplication.run(StudentApplication.class, args);
	}

}
