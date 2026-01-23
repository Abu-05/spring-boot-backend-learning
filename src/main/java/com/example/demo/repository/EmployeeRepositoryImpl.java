package com.example.demo.repository;

import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeRepositoryImpl() {
        employees.add(new Employee(1, "Ravi", 30000));
        employees.add(new Employee(2, "Suresh", 40000));
    }

    @Override
    public Employee findById(int empId) {
        for (Employee emp : employees) {
            if (emp.getEmpId() == empId) {
                return emp;
            }
        }
        throw new EmployeeNotFoundException("Employee with ID " + empId + " not found");
    }
    @Override
    public void save(Employee emp){
        employees.add(emp);
    }
    @Override
    public List<Employee> findAll(){
        return employees;
    }
}