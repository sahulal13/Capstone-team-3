package com.exception;

public class InvalidException extends Exception {
    public InvalidException(String message) {
        super(message);

    }

    public InvalidNameException(String message){
        super(message);
    }
    
}
