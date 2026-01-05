package com.example.demo;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public DataLoader(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Add sample students
        studentRepository.save(new Student("Alice Johnson", "alice@example.com", 20));
        studentRepository.save(new Student("Bob Smith", "bob@example.com", 22));
        studentRepository.save(new Student("Charlie Brown", "charlie@example.com", 21));
        studentRepository.save(new Student("Diana Prince", "diana@example.com", 23));
    }
}
