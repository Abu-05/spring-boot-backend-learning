package com.example.demo.service;

import com.example.demo.model.Employee;

public interface EmployeeService {
    Employee getEmployee(int empId);
    void addEmployee(Employee emp);
}
