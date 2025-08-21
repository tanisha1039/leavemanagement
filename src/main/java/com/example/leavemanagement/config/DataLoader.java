package com.example.leavemanagement.config;

import com.example.leavemanagement.entity.Employee;
import com.example.leavemanagement.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner loadEmployees(EmployeeRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                Employee a = new Employee();
                a.setName("Alice");
                a.setEmail("alice@example.com");

                Employee b = new Employee();
                b.setName("Bob");
                b.setEmail("bob@example.com");

                Employee c = new Employee();
                c.setName("Charlie");
                c.setEmail("charlie@example.com");

                repo.save(a);
                repo.save(b);
                repo.save(c);
            }
        };
    }
}
