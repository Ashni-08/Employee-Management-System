package com.ty.Employee.Management.System.controller;

import com.ty.Employee.Management.System.Model.EmployeeModel;
import com.ty.Employee.Management.System.entity.Employee;
import com.ty.Employee.Management.System.service.EmployeeServiceInterface;
import com.ty.Employee.Management.System.Exceptionhandler.Validation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeServiceInterface employeeService;

    public EmployeeController(EmployeeServiceInterface employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/register")
    public ResponseEntity<Employee> register(@RequestBody Employee employee) {
        Employee saved = employeeService.register(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<Employee> login(@RequestBody Employee  employee ) {
        Employee emp = employeeService.login(employee );
        return ResponseEntity.ok(emp);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee employee) {
        Employee updated = employeeService.update(id, employee);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        Employee emp = employeeService.getById(id);
        return ResponseEntity.ok(emp);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        List<Employee> list = employeeService.getAll();
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/getbysalary")
    public ResponseEntity<List<Employee>> getBySalaryGreaterThanTenThousand() {
        List<Employee>  employe=employeeService.getSalaryList();
        return ResponseEntity.ok(employe);

    }


}
