package br.com.alura.comex.infra.exception;

public class ValidacaoException extends RuntimeException{

    public ValidacaoException(String message) {
        super(message);
    }
}
