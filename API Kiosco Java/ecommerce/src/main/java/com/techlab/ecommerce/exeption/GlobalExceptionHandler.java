package com.techlab.ecommerce.exeption;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice // Esta clase intercepta Excepciones lanzada desde cualquier controller de la aplicacion
public class GlobalExceptionHandler extends RuntimeException {

    @ExceptionHandler(PrecioInvalidoExeption.class)
    public ResponseEntity<String> handlePrecioInvalido(PrecioInvalidoExeption e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(ProductoNoEncontradoExeption.class)
    public ResponseEntity<String> handleProductoNoEncontrado(ProductoNoEncontradoExeption e){
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<String> handleStockInsuficiente(StockInsuficienteException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(CategoriaNoEncontradaException.class)
    public ResponseEntity<String> handleCategoriaNoEncontrada(CategoriaNoEncontradaException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }



    
}