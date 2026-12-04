package com.interview.babel.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND )
public class EmployerNotFoundException extends RuntimeException{


    public EmployerNotFoundException(String message){
        super(message);
    }
}
