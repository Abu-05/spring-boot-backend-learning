package com.example.demo.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="employee")
public class Employee {
    @Id
    @NotNull(message = "Employee ID is required")
    private Integer empId;

    @NotBlank(message = "Employee name cannot be empty")
    private String empName;

    @Min(value = 1,message = "Salary must be grater than 0")
    private Integer salary;
    protected Employee() {
    }

    public Integer getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public Integer getSalary() {
        return salary;
    }

    public Employee(Integer empId, String empName, Integer salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }
}
