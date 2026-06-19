package com.examen.pedidos.exception;

import com.examen.pedidos.response.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PedidoNotFoundException.class)
    public BaseResponse<Object> handlePedidoNotFound(
            PedidoNotFoundException ex){

        return BaseResponse.builder()
                .codigo(HttpStatus.NOT_FOUND.value())
                .mensaje(ex.getMessage())
                .objeto(null)
                .build();
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public BaseResponse<Object> handleResourceNotFound(
            ResourceNotFoundException ex){

        return BaseResponse.builder()
                .codigo(HttpStatus.NOT_FOUND.value())
                .mensaje(ex.getMessage())
                .objeto(null)
                .build();
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public BaseResponse<Object> handleStock(
            StockInsuficienteException ex){

        return BaseResponse.builder()
                .codigo(HttpStatus.CONFLICT.value())
                .mensaje(ex.getMessage())
                .objeto(null)
                .build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public BaseResponse<Object> handleValidation(
            MethodArgumentNotValidException ex){

        Map<String,String> errores = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errores.put(
                                error.getField(),
                                error.getDefaultMessage()));

        return BaseResponse.builder()
                .codigo(HttpStatus.BAD_REQUEST.value())
                .mensaje("Errores de validación")
                .objeto(errores)
                .build();
    }

}
