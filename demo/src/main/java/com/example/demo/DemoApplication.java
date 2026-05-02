package com.example.demo;

import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner start(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			// On vérifie si l'admin existe déjà dans la base
			if (userRepository.findByUsername("admin").isEmpty()) {
				User admin = new User();
				admin.setUsername("admin");
				// "1234" sera haché par BCrypt avant d'entrer en base
				admin.setPassword(passwordEncoder.encode("1234"));
				admin.setRole("ADMIN");
				userRepository.save(admin);

				System.out.println("-----------------------------------------");
				System.out.println("SUCCÈS : Compte Admin créé (admin / 1234)");
				System.out.println("-----------------------------------------");
			} else {
				System.out.println("INFO : Le compte Admin existe déjà.");
			}
		};
	}
}