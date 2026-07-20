package com.techlab.ecommerce.exeption;

public class MarcaNoEncontradaException extends RuntimeException {
    public MarcaNoEncontradaException(String mensaje){
        super(mensaje);
    }
    
}
