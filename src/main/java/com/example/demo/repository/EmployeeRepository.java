package com.example.demo.repository;

import com.example.demo.model.Employee;
import java.util.List;

public interface EmployeeRepository {
    Employee findById(int empId);
    void save(Employee emp);
    List<Employee> findAll();
}
