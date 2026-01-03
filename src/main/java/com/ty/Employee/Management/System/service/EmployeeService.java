package com.ty.Employee.Management.System.service;

import com.ty.Employee.Management.System.Exceptionhandler.Validation;
import com.ty.Employee.Management.System.entity.Employee;
import com.ty.Employee.Management.System.repository.EmployeeRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;



import java.util.ArrayList;
import java.util.List;
@Repository
@Service
public class EmployeeService implements EmployeeServiceInterface {
 private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public Employee register(Employee employee) {
        List<String> errors = new ArrayList<>();
if(employee.getName()==null||employee.getName().isEmpty()){
    errors.add("Employee Name should not be empty");
}
if(employee.getEmail()==null||!employee.getEmail().contains("@")){
    errors.add("Invalid Email Format");
}
if(employee.getPassword()==null||employee.getPassword().length()<4){
    errors.add("Password should contain atleast 4 characters");
}
if(employee.getSalary()==null||employee.getSalary().isEmpty()){
    errors.add("Salary should not be empty");
}
if(!errors.isEmpty()){
    throw new Validation(errors.toString());
}

    return employeeRepository.save(employee);

}

    @Override
    public Employee login(String name, String password) {
        return null;
    }


@Override
 public Employee update(Long id, Employee employee){
    List<String>errors=new ArrayList<>();
    if(id==null||id==0){
        errors.add("No such ID exists");
    }
    if(employee.getName()==null||employee.getName().isEmpty()){
        errors.add("Employee Name should not be empty");
    }
    if(!errors.isEmpty()){
        throw new Validation(errors.toString());
    }
    Employee existing = employeeRepository.findById(id)
            .orElseThrow(() -> new Validation("Employee with id " + id + " not found"));

    existing.setName(employee.getName());
    existing.setEmail(employee.getEmail());
    existing.setSalary(employee.getSalary());
    existing.setPassword(employee.getPassword());
    employeeRepository.save(existing);
    return employeeRepository.save(existing);
}
@Override
public   Employee getById(Long id) {
    List<String> errors = new ArrayList<>();
    if (id == null || id == 0) {
        errors.add("No such ID exists");
    }
    if (!errors.isEmpty()) {
        throw new Validation(errors.toString());
    }
    Employee existing = employeeRepository.findById(id)
            .orElseThrow(() -> new Validation("Employee with id " + id + " not found"));
    return existing;
}
    @Override
    public List<Employee> getAll () {
        List<Employee> employees = employeeRepository.findAll();
        if (employees.isEmpty()) {
            throw new Validation(" No employees  found");
        }
        return employees;

    }
    @Override
    public List<Employee> getSalaryList() {
        return employeeRepository.findEmployeesWithSalaryGreaterThanTenThousand();
    }

    @Override
    public Employee login(Employee employee) {
        return null;
    }

    @Override
    public void delete (Long id){
        if (id == null || id == 0) {
            throw new Validation("Invalid employee ID");
        }
        if (!employeeRepository.existsById(id)) {
            throw new Validation("Employee with ID " + id + " not found");
        }
        employeeRepository.deleteById(id);
    }


}





