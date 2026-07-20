package com.techlab.ecommerce.controller;

import java.util.List;

//import javax.management.RuntimeErrorException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlab.ecommerce.model.DetalleVenta;
//import com.techlab.ecommerce.exeption.ProductoNoEncontradoExeption;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.service.ProductoServicio;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController // Le dice a spring que esta clase va a manejar requests HTP y que las respuestas se van a serializar
//automanticamente a JSON. Sin esta anotación, Spring no sabe que esta clase es un controlador.
@RequestMapping("/productos") //Define una URL base. Todo endpoint de esta clase va a empezar con /productos
public class ProductoController {
    
    private final ProductoServicio service; // Inyeccion por constructor - Servicio no se crea con new. Spring lo crea automaticamente y se lo pasa al controlador

    public ProductoController(ProductoServicio service){
        this.service = service;
    }

    @GetMapping // Mapea el método listarProductos() a una reques HTTP GET. Cuando alguien haga GET /productos, Spring ejecuta ese metodo
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> lista = service.getListaProductos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obteneProducto(@PathVariable int id){
        Producto prod = service.buscarProductoId(id);
        return ResponseEntity.ok(prod);            
    }


    @PostMapping("") // --**Modificar el metodo para que reciba un producto**--
    public ResponseEntity<Producto> creaProducto(@Valid @RequestBody Producto producto) {
        Producto nuevoProducto = service.agregarProducto(producto);
        return ResponseEntity.ok(nuevoProducto); 
    }
    

    @PutMapping("/{id}")
    public String modificarProducto(@PathVariable int id, @Valid @RequestBody Producto p) {
        service.modificarProducto(id, p);
        
        return "Producto modificado exitosamente";
    }

    @PutMapping("/devolver-stock")
    public String devolverStock(@Valid @RequestBody List<DetalleVenta> listaDetalleVenta) {
        service.recontarStock(listaDetalleVenta);
        
        return "Cancelado exitosamente";
    }
    
    
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable int id){
        service.eliminarProducto(id);
        return "Producto eliminado correctamente";
    }
}
