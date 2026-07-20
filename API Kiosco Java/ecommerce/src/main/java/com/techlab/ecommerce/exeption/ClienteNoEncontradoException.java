package com.techlab.ecommerce.exeption;

public class ClienteNoEncontradoException extends RuntimeException {
    public ClienteNoEncontradoException(String mensaje){
        super(mensaje);
    }
    
}
