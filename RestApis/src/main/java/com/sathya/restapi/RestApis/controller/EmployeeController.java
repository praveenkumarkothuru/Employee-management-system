package com.sathya.restapi.RestApis.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.swing.JList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sathya.restapi.RestApis.model.EmployeeModel;
import com.sathya.restapi.RestApis.model.NameSalaryDto;
import com.sathya.restapi.RestApis.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeservice;

    // POST: save one employee
    @PostMapping("/save")
    public ResponseEntity<EmployeeModel> saveEmployeeData(@Valid @RequestBody EmployeeModel employeeModel) {
        EmployeeModel savedEmployee = employeeservice.saveEmployeeRepository(employeeModel);
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("INFO", "Data saved successfully")
                .body(savedEmployee);
    }

    // GET all
    @GetMapping("/getall")
    public ResponseEntity<List<EmployeeModel>> getEmployee() {
        List<EmployeeModel> employees = employeeservice.getallEmployee();
        return ResponseEntity.status(HttpStatus.OK)
                .header("INFO", "Data retrieved successfully")
                .body(employees);
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeModel> getEmployeebyid(@PathVariable("id") long id) {
        EmployeeModel employee = employeeservice.getEmployeebyid(id);
        return ResponseEntity.ok(employee);
    }

    // DELETE by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id") long id) {
        employeeservice.deleteEmployeebyid(id);
        return ResponseEntity.noContent().build();
    }

    // PUT (Update all fields)
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeModel> updateEmployeeeById(@PathVariable("id") long id,
            @RequestBody EmployeeModel updateEmployeedetails) {
        EmployeeModel employeeModel = employeeservice.upadateEmployeeById(id, updateEmployeedetails);
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "data update successfully")
                .body(employeeModel);
    }

    // PATCH (Partial update)
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeModel> updateSpecificDetails(@PathVariable("id") long id,
            @RequestBody Map<String, Object> updatespecificdetails) {
        EmployeeModel employeeModel = employeeservice.upadatespecificdetails(id, updatespecificdetails);
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "data update successfully")
                .body(employeeModel);
    }

    // Bulk save
    @PostMapping("/bulk")
    public ResponseEntity<List<EmployeeModel>> saveAllEmployees(@RequestBody List<EmployeeModel> employeeModels) {
        List<EmployeeModel> savedEmployees = employeeservice.saveAllEmployeedata(employeeModels);
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("INFO", "Data saved successfully")
                .body(savedEmployees);
    }

    // Count
    @GetMapping("/count")
    public ResponseEntity<Long> getAllEmployeecount() {
        Long count = employeeservice.countEmployees();
        return ResponseEntity.status(HttpStatus.OK)
                .header("info", "data is returned")
                .body(count);
    }

    // Delete all
    @DeleteMapping("/deleteAll")
    public ResponseEntity<Void> deleteAllEmployee() {
        employeeservice.deleteAllemploee();
        return ResponseEntity.noContent().build();
    }

    // Search by email
    @GetMapping("/search1")
    public ResponseEntity<Optional<EmployeeModel>> getByEmail(@RequestParam("email") String email) {
        Optional<EmployeeModel> employee = employeeservice.getemployeeByEmail(email);
        return ResponseEntity.ok(employee);
    }
    
    @GetMapping("/search2")
	public ResponseEntity<List<EmployeeModel>> getEmployeeByGender(@RequestParam("gender") String gender)
	{	
		List<EmployeeModel> genderFind=employeeservice.getEmpByGender(gender);
		return ResponseEntity.ok(genderFind);
		
	}
	
	
	@GetMapping("/search3")
	public ResponseEntity<List<EmployeeModel>> getEmployeeByDeptOrGender(@RequestParam("dept") String dept, @RequestParam("gender") String gender)
	{	
		List<EmployeeModel> deptOrGender=employeeservice.getEmpByDeptOrGender(dept,gender);
		return ResponseEntity.ok(deptOrGender);
		
	}
	
	
	@GetMapping("/search4")
	public ResponseEntity<List<EmployeeModel>> getEmployeeBySalatyGreaterThen(@RequestParam("minSalary") double minSalary )
	{	
		List<EmployeeModel> greaterSalary=employeeservice.getEmpBySalaryGreaterThen(minSalary);
		return ResponseEntity.ok(greaterSalary);
		
	}
	
	@GetMapping("/search5")
	public ResponseEntity<List<EmployeeModel>> getEmployeeBySalatyLessThen(@RequestParam("maxSalary") double maxSalary )
	{	
		List<EmployeeModel> lessSalary=employeeservice.getEmpByLessThen(maxSalary);
		return ResponseEntity.ok(lessSalary);
		
	}
	
	
	@GetMapping("/search6")
	public ResponseEntity<List<EmployeeModel>> getEmployeeBySalatyBetween(@RequestParam("minSalary") double minSalary, @RequestParam("maxSalary") double maxSalary)
	{
		List<EmployeeModel>salaryBetween =employeeservice.getEmpBySalaryBetween(minSalary,maxSalary);
		return ResponseEntity.ok(salaryBetween);
		
	}
//	
//	@PostMapping("/save1")
//    public EmployeeModel saveEmployee(@RequestBody EmployeeModel employee) {
//        return employeeservice.saveEmployee(employee);
//	
//	}
	@GetMapping("/nameandsalary")
	public ResponseEntity<List<NameSalaryDto>>getNameAndsalary(){
		List<NameSalaryDto>employee=employeeservice.getNameAndSalary();
			return ResponseEntity.ok(employee);
		
	}
	
 }

