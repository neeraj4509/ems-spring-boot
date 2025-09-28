package com.example.ems.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.ems.model.Employee;

@Service
public class EmployeeService {
	
	private List<Employee> employees = new ArrayList<>();
	
	public void addEmployee(Employee e) {
		employees.add(e);
	}
	
	public List<Employee> getAllEmployees(){
		return employees;
	}
	
}
