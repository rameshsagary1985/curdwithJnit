package com.example.curdwithJnit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdwithJnit.model.Employee;
import com.example.curdwithJnit.service.EmployeeServiceImpl;

@RestController
//@RequestMapping("/employees/v1")
public class EmployeeController {

    @Autowired
    private EmployeeServiceImpl employeeService;
    
    
    @GetMapping("/getEmployee/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return employeeService.getEmployee(id);//.orElse(null);
    }

    @PostMapping("/addEmployee")
    public String addEmployee(@RequestBody Employee employee) {
        return employeeService.addEmployee(employee);
    }

   

//    @GetMapping
//    public List<Employee> getAllEmployees() {
//        return employeeService.getAllEmployees();
//    }

    @PutMapping("/updateEmployee")
    public String updateEmployee(@RequestBody Employee employee) {
       return  employeeService.updateEmployee(employee);//.orElse(null);
       
    }

   /* @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }*/
}