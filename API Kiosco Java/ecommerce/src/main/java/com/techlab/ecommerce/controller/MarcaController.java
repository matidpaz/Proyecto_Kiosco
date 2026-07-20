package com.techlab.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.techlab.ecommerce.model.Marca;
import com.techlab.ecommerce.service.MarcaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/marcas")
public class MarcaController {
    private final MarcaService service;

    public MarcaController(MarcaService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Marca>> listarMarcas() {
        List<Marca> lista = service.obtenerMarcas();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Marca> obtenerMarca(@PathVariable int id){
        Marca marca = service.obtenerMarcaPorId(id);
        return ResponseEntity.ok(marca);            
    }


    @PostMapping("")
    public String creaMarca(@Valid @RequestBody Marca marca) {
        service.crearMarca(marca);
        return "Marca creada exitosamente"; 
    }
    

    @PutMapping("/{id}")
    public String modificarMarca(@PathVariable int id, @Valid @RequestBody Marca m) {
        service.modificarMarca(id, m);
        return "Marca modificada exitosamente";
    }
    
    //No deberia eliminar elementos de una tabla por las restricciones de estas
    // @DeleteMapping("/{id}")
    // public String eliminarMarca(@PathVariable int id){
    //     service.eliminarMarca(id);
    //     return "Marca eliminada correctamente";
    // }
}