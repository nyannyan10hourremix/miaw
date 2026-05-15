package org.example.exception;

//exception class
public class InvalidInputException extends Exception{

    //we declare our own error
    public InvalidInputException(String message) {
        super(message);
    }
}
