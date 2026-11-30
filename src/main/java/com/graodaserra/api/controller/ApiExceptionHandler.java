package com.graodaserra.api.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail tratarConflitoDeVinculo() {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                "A operação está em conflito com os vínculos entre clientes, produtos e pedidos."
        );
    }
}
