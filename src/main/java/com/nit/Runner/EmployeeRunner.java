package com.nit.Runner;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import com.nit.Entity.Employee;
import com.nit.service.EmployeeService;

@Component
public class EmployeeRunner implements CommandLineRunner{
	
	
	@Autowired
	EmployeeService e;

	@Override
	public void run(String... args) throws Exception {
		
		String saveEmployeeWithAddress = e.saveEmployeeWithAddress();
		System.out.println(saveEmployeeWithAddress);
		Optional<Employee> employeeDetails = e.getEmployeeDetails(101L);
		System.out.println(employeeDetails);
		
	
		
	}

}
