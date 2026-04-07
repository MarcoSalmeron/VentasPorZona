package com.futuro_digital.ventas_zona.Controllers;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.sql.SQLException;

@Slf4j
@RestControllerAdvice
public class ExceptionController {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> entityNotFoundException(EntityNotFoundException ex){
        log.warn("Exception Handler: "+ex.getClass()+" ejecutado!");
        return new ResponseEntity<>("Entidad no encontrada -> "+ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> illegalArgumentException(IllegalArgumentException ex){
        log.warn("Exception Handler: "+ex.getClass()+" ejecutado!");
        return new ResponseEntity<>("Parametro invalido -> "+ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<String> handlerMissingParams(MissingServletRequestParameterException ex) {
        log.warn("Exception Handler: "+ex.getClass()+" ejecutado!");
        return new ResponseEntity<>("Falta parámetro requerido: " + ex.getParameterName(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handlerMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex){
        log.warn("Exception Handler: "+ex.getClass()+" ejecutado!");
        return new ResponseEntity<>("Tipo de Dato Incorrecto -> "+ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SQLException.class)
    public ResponseEntity<String> sqlException(SQLException ex){
        log.warn("Exception Handler: "+ex.getClass()+" ejecutado!");
        return new ResponseEntity<>("Error en la base de datos -> "+ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
        log.warn("Exception Handler: "+ex.getClass()+" ejecutado!");
        return new ResponseEntity<>("Error de formato en el JSON -> " + ex.getMostSpecificCause().getMessage(), HttpStatus.BAD_REQUEST);
    }

}
