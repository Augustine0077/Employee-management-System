package com.example.employee_management.Service;


import com.example.employee_management.Controller.Exception.EmployeeNotFoundException;
import com.example.employee_management.Repository.EmployeeRepository;
import com.example.employee_management.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException ("Employee not found with id "+id));

    }

    public Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id ,Employee updateEmployee){

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " +id));
        existingEmployee.setName(updateEmployee.getName());
        existingEmployee.setEmail(updateEmployee.getEmail());
        updateEmployee.setDepartment(existingEmployee.getDepartment());
        updateEmployee.setSalary(existingEmployee.getSalary());

        return employeeRepository.save(existingEmployee);
    }

    public void deletEmployee(Long id){
          if (!employeeRepository.existsById(id))
          {
          throw  new RuntimeException("Employee not found");
          }
          employeeRepository.deleteById(id);
    }
}
