package br.com.alura.comex.infra.errorhandling;

public class ValidationError extends RuntimeException {

    public ValidationError(String message) {
        super(message);
    }

    

}
