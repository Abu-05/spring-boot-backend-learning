package com.example.demo.service;

import java.util.List;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee getEmployee(int empId) {
        return employeeRepository.findById(empId);
    }

    @Override
    public Employee addEmployee(Employee emp) {
         employeeRepository.save(emp);
         return emp;
    }
    @Override
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }
}