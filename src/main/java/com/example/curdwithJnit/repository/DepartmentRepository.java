package com.example.curdwithJnit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.curdwithJnit.model.Department;


public interface DepartmentRepository extends JpaRepository<Department, Long> {
    @Query("SELECT e FROM Department e WHERE e.name = :name")
    List<Department> findByName(@Param("name") String name);
    
    

   }