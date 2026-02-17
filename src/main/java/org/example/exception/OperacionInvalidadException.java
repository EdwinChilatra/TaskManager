package org.example.exception;

public class OperacionInvalidadException extends RuntimeException {

    public OperacionInvalidadException(String mensaje){
        super(mensaje);
    }

}
