package com.sathya.restapi.RestApis.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.RestApis.Exception.EmployeeNotFoundExcepton;
import com.sathya.restapi.RestApis.model.EmployeeModel;
import com.sathya.restapi.RestApis.model.NameSalaryDto;
import com.sathya.restapi.RestApis.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;
	

    // Save single employee
    public EmployeeModel saveEmployeeRepository(EmployeeModel employeeModel) {
        return employeeRepository.save(employeeModel);
    }

    // Get all employees
    public List<EmployeeModel> getallEmployee() {
        return employeeRepository.findAll();
    }

    // Get employee by ID
    public EmployeeModel getEmployeebyid(long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundExcepton("Employee with ID " + id + " not found"));
    }

    // Delete by ID
    public void deleteEmployeebyid(long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        } else {
            throw new EmployeeNotFoundExcepton("Employee with ID " + id + " not found");
        }
    }

    // Update (PUT)
    public EmployeeModel upadateEmployeeById(long id, EmployeeModel updateEmployeedetails) {
        EmployeeModel existingemp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundExcepton("Employee with ID " + id + " not found"));

        existingemp.setName(updateEmployeedetails.getName());
        existingemp.setSalary(updateEmployeedetails.getSalary());
        existingemp.setDept(updateEmployeedetails.getDept());
        existingemp.setGender(updateEmployeedetails.getGender());
        existingemp.setEmail(updateEmployeedetails.getEmail());

        return employeeRepository.save(existingemp);
    }

    // Partial Update (PATCH)
    public EmployeeModel upadatespecificdetails(long id, Map<String, Object> updatespecificdetails) {
        EmployeeModel existingemp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundExcepton("Employee with ID " + id + " not found"));

        updatespecificdetails.forEach((key, value) -> {
            switch (key) {
                case "name":
                    existingemp.setName((String) value);
                    break;
                case "salary":
                    existingemp.setSalary(Double.valueOf(value.toString()));
                    break;
                case "dept":
                    existingemp.setDept((String) value);
                    break;
                case "gender":
                    existingemp.setGender((String) value);
                    break;
                case "email":
                    existingemp.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field '" + key + "' is not available for update");
            }
        });

        return employeeRepository.save(existingemp);
    }

    // Bulk save
    public List<EmployeeModel> saveAllEmployeedata(List<EmployeeModel> employeeModels) {
        return employeeRepository.saveAll(employeeModels);
    }

    // Count
    public Long countEmployees() {
        return employeeRepository.count();
    }

    // Delete all
    public void deleteAllemploee() {
        employeeRepository.deleteAll();
    }

    // Search by email
    public Optional<EmployeeModel> getemployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }
    
    //search by gender
    public List<EmployeeModel> getEmpByGender(String gender) {
		List<EmployeeModel> genderEmp = employeeRepository.findByGender(gender);
		return genderEmp;
	}

//search gender or dept
	public List<EmployeeModel> getEmpByDeptOrGender(String dept, String gender) {
	List<EmployeeModel> byDeptOrGender = employeeRepository.findByDeptOrGender(dept, gender);
		return byDeptOrGender;
	}

// search min salary
	public List<EmployeeModel> getEmpBySalaryGreaterThen(double minSalary) {
	List<EmployeeModel> bySalaryGreaterThen = employeeRepository.findBySalaryGreaterThan(minSalary);
		return bySalaryGreaterThen;
	}


//search max salary
	public List<EmployeeModel> getEmpByLessThen(double maxSalary) {
		List<EmployeeModel> bySalaryLessThen = employeeRepository.findBySalaryLessThan(maxSalary);
		return bySalaryLessThen;
	}

//search min ,max salary
	public List<EmployeeModel> getEmpBySalaryBetween(double minSalary, double maxSalary) {
		List<EmployeeModel> bySalaryBetween = employeeRepository.findBySalaryBetween(minSalary, maxSalary);
		return bySalaryBetween;
	}
	
//	public EmployeeModel saveEmployee(EmployeeModel employeeModel) {
//	    // Check if email already exists
//	    if(employeeRepository.existsByEmail(employeeModel.getEmail())) {
//	        throw new RuntimeException("Email already exists!");
//	    }
//	    // Save the employee
//	    return employeeRepository.save(employeeModel);
//	}

	//name and salary
		public List<NameSalaryDto> getNameAndSalary() {
			return employeeRepository.findNameAndSalary();
		}


	
}
