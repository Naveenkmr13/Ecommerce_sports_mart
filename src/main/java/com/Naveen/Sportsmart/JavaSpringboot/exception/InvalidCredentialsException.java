package com.Naveen.Sportsmart.JavaSpringboot.exception;

public class InvalidCredentialsException extends RuntimeException{
    public InvalidCredentialsException(String message){
        super(message);
    }
}
