package com.techlab.ecommerce.exeption;

public class CategoriaNoEncontradaException extends RuntimeException {
    public CategoriaNoEncontradaException(String mensaje){
        super(mensaje);
    }
}
