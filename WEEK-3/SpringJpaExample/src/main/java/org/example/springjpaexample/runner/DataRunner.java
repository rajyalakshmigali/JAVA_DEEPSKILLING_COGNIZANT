package org.example.springjpaexample.runner;

import org.example.springjpaexample.entity.Student;
import org.example.springjpaexample.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataRunner implements CommandLineRunner {

    private final StudentRepository repository;

    public DataRunner(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        Student student = new Student(101, "Rajyalakshmi", "Java");

        repository.save(student);

        System.out.println("Student saved successfully!");

    }
}