package com.nit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Entity.Address;
import com.nit.Entity.Employee;
import com.nit.Repository.AddressRepository;
import com.nit.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository empRepo;
	
	@Autowired
	AddressRepository addRepo;
	
	public String saveEmployeeWithAddress() {
		Address a = new Address(201L, "Ameerpet", "Hyderabad", "Telangana", "516000");
		Employee e=new Employee(1001L,"Shivani" , "IT", 50000.0, a);
		Employee employee = empRepo.save(e);
		return employee.getEmpName()+" Employee Record Added.";
		
		}
	
	public Optional<Employee>getEmployeeDetails(Long id){
		Optional<Employee> byId = empRepo.findById(id);
		return byId;
	}
	
	


}
