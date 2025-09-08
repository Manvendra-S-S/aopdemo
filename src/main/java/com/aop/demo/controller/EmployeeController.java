package com.aop.demo.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aop.demo.entity.Employee;
import com.aop.demo.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/getAll")
	public ResponseEntity<?> getAllEmp(){
		return new ResponseEntity<List<Employee>>(employeeService.getAllEmps(),HttpStatus.ACCEPTED);
	}
	
//	@GetMapping("/getAll")
//	public ResponseEntity<?> testGet{
//		return new ResponseEntity<List<Employee>>(employeeService.getAllEmps(),HttpStatus.ACCEPTED);
//	}
//	
	@PostMapping("/add")
	public ResponseEntity<?> addEmployee(@RequestBody Employee e){
		return new ResponseEntity<Employee>(employeeService.addEmployee(e),HttpStatus.CREATED);
	}

}
