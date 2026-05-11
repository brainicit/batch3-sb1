package com.bit.employee_h2.service;

import com.bit.employee_h2.entity.Employee;
import com.bit.employee_h2.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee saveEmployee(Employee e){
        return repository.save(e);
    }

    public List<Employee> getAllEmployee(){
        return  repository.findAll();
    }
}
