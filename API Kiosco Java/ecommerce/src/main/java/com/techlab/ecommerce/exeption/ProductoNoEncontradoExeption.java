package com.techlab.ecommerce.exeption;

public class ProductoNoEncontradoExeption extends RuntimeException {
    public ProductoNoEncontradoExeption(String mensaje){
        super(mensaje);
    }
}
