package com.example.employee_management.Controller.Exception;

public class EmployeeNotFoundException extends  RuntimeException{
    public EmployeeNotFoundException( String message){
        super(message);
    }
}
