package org.formation.proxibanque.controller;

import org.formation.proxibanque.exception.SoldeInsuffisantException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({SoldeInsuffisantException.class, IllegalArgumentException.class})
    String handle(RuntimeException e) {
        return e.getMessage();
    }
}