package com.productlist.Product.exceptions;


import com.productlist.Product.dto.ExceptionHandlerDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {


    // category already exist exception
    @ExceptionHandler(CategoryAlreadyExistException.class)
    public ResponseEntity<ExceptionHandlerDTO> handleCategoryAlreadyExistException(CategoryAlreadyExistException ex,
                                                                WebRequest webRequest){

        ExceptionHandlerDTO exceptionHandlerDTO = new ExceptionHandlerDTO(
                webRequest.getDescription(false),
                HttpStatus.CONFLICT,
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(exceptionHandlerDTO);
    }


    // category not found exception
    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ExceptionHandlerDTO> handleCategoryNotFoundException(CategoryNotFoundException ex,
                                                            WebRequest webRequest){

        ExceptionHandlerDTO exceptionHandlerDTO = new ExceptionHandlerDTO(
                webRequest.getDescription(false),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionHandlerDTO);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionHandlerDTO> handleGlobalException(Exception ex,
                                                            WebRequest webRequest){

        ExceptionHandlerDTO exceptionHandlerDTO = new ExceptionHandlerDTO(
                webRequest.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionHandlerDTO);
    }
}
