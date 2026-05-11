package com.bit.employee_h2.service;

import com.bit.employee_h2.entity.Employee;
import com.bit.employee_h2.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Employee updateEmployee(Long id,Employee employee){
       Optional<Employee> op = repository.findById(id);
        Employee emp = null;
        if (op.isPresent()) {
             emp = op.get();
        }
        emp.setEmail("abc@gmail.com");
        emp.setDepartment("itc");
      return   repository.save(emp);
    }
}
