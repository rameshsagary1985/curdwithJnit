package com.example.curdwithJnit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.curdwithJnit.model.Department;
import com.example.curdwithJnit.service.DepartmentServiceI;

@RestController
//@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentServiceI departmentService;
    
    @GetMapping("/getDepartment/{id}")
    public Department getDepatment(@PathVariable Long id) {
        return departmentService.getDepartment(id);//.orElse(null);
    }


    @PostMapping("/getDepartment")
    public String addDepartment(@RequestBody Department department) {
        return departmentService.addDepartment(department);
    }

   
   

    @PutMapping("/updateDepartment")
    public String updateDepartment(@RequestBody Department department) {
    	 return departmentService.updateDepartment(department);
    }

    
}