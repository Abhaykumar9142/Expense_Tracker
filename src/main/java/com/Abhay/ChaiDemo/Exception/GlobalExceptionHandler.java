package com.Abhay.ChaiDemo.Exception;
import com.Abhay.ChaiDemo.Module.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserNotFoundException(UserNotFoundException ex){
        return new ResponseEntity<>(new ErrorResponseDto("USER_NOT_FOUND", ex.getMessage()),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> MethodArgumentNotValidException(MethodArgumentNotValidException ex){

        HashMap<String,String>fieldErrors=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->{
                fieldErrors.put(error.getField(), error.getDefaultMessage());
        }
        );

        StringBuilder errorMsg=new StringBuilder();
        for(String field:fieldErrors.keySet()){
            errorMsg.append(field).append(" : ").append(fieldErrors.get(field)).append("\n");
        }

        return new ResponseEntity<>(new ErrorResponseDto("BAD_REQUEST", errorMsg.toString()),HttpStatus.BAD_REQUEST);
    }
 
}
