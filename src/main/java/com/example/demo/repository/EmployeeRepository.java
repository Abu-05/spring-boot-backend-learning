package com.example.demo.repository;

import com.example.demo.model.Employee;

public interface EmployeeRepository {
    Employee findById(int empId);
    void save(Employee emp);
}
