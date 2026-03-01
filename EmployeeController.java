package com.example.employee_management.controller;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    @PostMapping("/add")
    public String addEmployee(@RequestBody Employee emp){
        repo.save(emp);
        return "Employee added successfully";
    }

    @GetMapping("/all")
    public List<Employee> getAllEmployees(){
        return repo.findAll();
    }

    // temporary browser testing (no postman needed)
    @GetMapping("/testadd")
    public String testAdd(){
        Employee e = new Employee();
        e.setName("Bhargavi");
        e.setEmail("bhargavi@gmail.com");
        e.setDepartment("IT");
        e.setSalary(50000);

        repo.save(e);
        return "Employee inserted";
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return repo.findById(id).orElse(null);
    }

    @PutMapping("/update/{id}")
    public String updateEmployee(@PathVariable int id, @RequestBody Employee emp){

        Employee existing = repo.findById(id).orElse(null);

        if(existing == null){
            return "Employee not found";
        }

        existing.setName(emp.getName());
        existing.setEmail(emp.getEmail());
        existing.setDepartment(emp.getDepartment());
        existing.setSalary(emp.getSalary());

        repo.save(existing);

        return "Employee updated successfully";
    }

    @GetMapping("/testupdate")
    public String testUpdate(){

        Employee existing = repo.findById(1).orElse(null);

        if(existing == null){
            return "Employee not found";
        }

        existing.setName("Updated Bhargavi");
        existing.setSalary(80000);

        repo.save(existing);

        return "Employee updated";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id){

        Employee existing = repo.findById(id).orElse(null);

        if(existing == null){
            return "Employee not found";
        }

        repo.deleteById(id);
        return "Employee deleted successfully";
    }

    @GetMapping("/testdelete")
    public String testDelete(){

        repo.deleteById(1);
        return "Employee deleted";
    }
}