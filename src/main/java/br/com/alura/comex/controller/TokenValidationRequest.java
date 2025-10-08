package br.com.alura.comex.controller;

public class TokenValidationRequest {

    private String token;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "TokenValidationRequest{" +
                "token='" + token + '\'' +
                '}';
    }
}
