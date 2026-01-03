package com.ty.Employee.Management.System.repository;

import com.ty.Employee.Management.System.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

Employee findByNameAndPassword(String name,String password);

    @Query("SELECT e FROM Employee e WHERE CAST(e.salary AS int) > 1000")
    List<Employee> findEmployeesWithSalaryGreaterThanTenThousand();




}
