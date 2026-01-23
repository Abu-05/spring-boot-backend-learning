package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id){
        return employeeService.getEmployee(id);
    }
    @PostMapping
    public ResponseEntity<String> addEmployee(@Valid @RequestBody Employee emp) {
        employeeService.addEmployee(emp);
        return ResponseEntity.status(HttpStatus.CREATED).body("Employee added");
    }
    @GetMapping("/all")
    public List <Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

}
