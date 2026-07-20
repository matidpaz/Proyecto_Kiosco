package com.techlab.ecommerce.exeption;

/**
 * PrecioInvalidoExeption
 */
public class PrecioInvalidoExeption extends RuntimeException {
    public PrecioInvalidoExeption(String mensaje){
        super(mensaje);
    }
}
