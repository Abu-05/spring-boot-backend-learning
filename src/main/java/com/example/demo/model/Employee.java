package com.example.demo.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Employee {

    @NotNull(message = "Employee ID is required")
    private int empId;

    @NotBlank(message = "Employee name cannot be empty")
    private String empName;

    @Min(value = 1,message = "Salary must be grater than 0")
    private int salary;

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public int getSalary() {
        return salary;
    }

    public Employee(int empId, String empName, int salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }
}
