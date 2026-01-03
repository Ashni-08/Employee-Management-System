package com.ty.Employee.Management.System.service;

import com.ty.Employee.Management.System.entity.Employee;

import java.util.List;


public interface EmployeeServiceInterface {
    Employee register(Employee employee);
    Employee login(String name, String password);


    Employee update(Long id, Employee employee);
    Employee getById(Long id);
    List<Employee> getAll();
    void delete(Long id);
    List<Employee> getSalaryList();

    Employee login(Employee employee);
}
