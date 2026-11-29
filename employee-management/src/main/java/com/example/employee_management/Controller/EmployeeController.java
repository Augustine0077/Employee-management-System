package com.example.employee_management.Controller;

import com.example.employee_management.Service.EmployeeService;
import com.example.employee_management.entity.Employee;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;


    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @GetMapping
    public List<Employee> getEmployee(){
        return employeeService.getEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployById(@PathVariable Long id){
        return employeeService.getEmployById(id);

    }

    @PostMapping
    //Employee chenged to ResponceEntity
    public  ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee){
        Employee  savedEmployee = employeeService.saveEmployee(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")

    public Employee updateEmployee(@PathVariable Long id,@Valid @RequestBody Employee employee ){

        return employeeService.updateEmployee(id,employee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        employeeService.deletEmployee(id);
        return  ResponseEntity.noContent().build();
        
        //ResponseEntity<Void>	Response without a body
        //deleteEmployee(id)	Calls service to delete the employee
        //noContent()	Creates a response with status 204
        //build()	Builds the final response
    }

}
