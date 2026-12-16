package com.fullstack.Exception;

import com.fullstack.dtos.ExceptionResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(duplicateCredentialsException.class)
    public ResponseEntity<ExceptionResponseDto> handleDuplicates(duplicateCredentialsException dup, HttpServletRequest request){

        ExceptionResponseDto exceptionResponseDto=new ExceptionResponseDto(
                LocalDateTime.now(), HttpStatus.CONFLICT.value(),HttpStatus.CONFLICT.getReasonPhrase(),dup.getMessage(),request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body(exceptionResponseDto);
    }


    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> runTimeException(RuntimeException exp){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Duplicate name Occurs");
    }
}
