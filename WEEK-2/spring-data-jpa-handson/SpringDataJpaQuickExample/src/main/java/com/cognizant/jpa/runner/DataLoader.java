package com.cognizant.jpa.runner;

import com.cognizant.jpa.model.Employee;
import com.cognizant.jpa.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository repository;

    public DataLoader(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        repository.save(new Employee(101, "Rajyalakshmi", 50000));

        repository.findAll().forEach(System.out::println);
    }
}