package com.bit.employee_h2.controller;

import com.bit.employee_h2.entity.Employee;
import com.bit.employee_h2.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee saveEmployee(@RequestBody  Employee employee){

        return service.saveEmployee(employee);
    }

    @GetMapping("/retrive")
    public List<Employee> getAllEmployee(){

        return  service.getAllEmployee();
    }

    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return service.updateEmployee(id,employee);
    }


}
