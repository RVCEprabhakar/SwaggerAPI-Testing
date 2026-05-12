package com.example.swagger.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.swagger.entity.Employee;
import com.example.swagger.repository.EmployeeRepo;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@Tag(name="Employee",description="test employee controller")
public class EmpController {
	
	@Autowired
	private EmployeeRepo repo;
	
	@PostMapping
	public Employee save(Employee emp) {
		return repo.save(emp);
	}
	

}
