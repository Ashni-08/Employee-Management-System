package com.ty.Employee.Management.System.Exceptionhandler;

public class Validation extends RuntimeException{
    public Validation(String message) {
        super(message);
    }
}
