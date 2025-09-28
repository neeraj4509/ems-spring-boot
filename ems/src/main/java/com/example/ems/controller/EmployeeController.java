package com.example.ems.controller;

import java.util.*;

import org.springframework.web.bind.annotation.*;

import com.example.ems.model.Employee;
import com.example.ems.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	
	private final EmployeeService service;
	
	public EmployeeController(EmployeeService service) {
		this.service = service;
	}
	
	@PostMapping
	public String addEmployee(@RequestBody Employee e) {
		service.addEmployee(e);
		return "Employee added!";
	}
	
	@GetMapping
	public List<Employee>getAllEmployees(){
		return service.getAllEmployees();
	}
}
