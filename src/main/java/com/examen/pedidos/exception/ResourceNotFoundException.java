package com.examen.pedidos.exception;

public class ResourceNotFoundException extends RuntimeException {

    //para cliente y producto
    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
    }

}