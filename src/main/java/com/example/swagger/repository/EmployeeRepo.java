package com.example.swagger.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.swagger.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
	
	

}
