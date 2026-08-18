package com.logan.employee_api.controller;

import com.logan.employee_api.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public Employee employees() {

        return new Employee(
                1L,
                "Loganathan",
                "Engineering");
    }
}