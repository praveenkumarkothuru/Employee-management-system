package com.sathya.restapi.RestApis.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.sathya.restapi.RestApis.model.EmployeeModel;
import com.sathya.restapi.RestApis.model.NameSalaryDto;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeModel, Long> {
    Optional<EmployeeModel> findByEmail(String email);

	List<EmployeeModel> findByGender(String gender);

	List<EmployeeModel> findByDeptOrGender(String dept, String gender);

	List<EmployeeModel> findBySalaryGreaterThan(double minSalary);

	List<EmployeeModel> findBySalaryLessThan(double maxSalary);

	List<EmployeeModel> findBySalaryBetween(double minSalary, double maxSalary);
	
	
boolean existsByEmail(String email);


@Query("SELECT e.name, e.salary FROM EmployeeModel e")
List<NameSalaryDto> findNameAndSalary();

}
