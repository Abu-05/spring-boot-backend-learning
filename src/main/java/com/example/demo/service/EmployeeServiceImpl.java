package com.example.demo.service;

import java.util.HashMap;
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
    public Employee getEmployee(int id){
        return employeeRepository.findById(id)
            .orElseThrow(()-> new RuntimeException("Employee not found with id: " + id));
    }
    public Employee addEmployee(Employee emp){
        return employeeRepository.save(emp);
    }
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }
}