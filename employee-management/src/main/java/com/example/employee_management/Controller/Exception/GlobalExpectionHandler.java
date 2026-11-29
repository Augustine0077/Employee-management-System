package com.example.employee_management.Controller.Exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExpectionHandler {
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String> handlingEmployyeNotfoundException(EmployeeNotFoundException ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    //@ExceptionHandler(MethodArgumentNotValidException.class)
    //Purpose: Tells Spring that this method will handle validation exceptions.

        public ResponseEntity<String> handleVlidateException(MethodArgumentNotValidException ex){
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
        //ex.getBindingResult()
        //Purpose: Gets the results of the validation process, including the errors that were found.

        //.getFieldErrors()
        //Purpose: Retrieves the validation errors associated with individual fields.
        //For example, the name field, email field and salary field.
        //.get(0)
        //Purpose: Retrieves the first error from the list.
        //.getDefaultMessage()
        //Purpose: Retrieves the message we defined inside the validation annotation.
        //For example:
        //@NotBlank(message = "Name cannot be empty")
        //The default message will be Name cannot be empty.


    }
}
