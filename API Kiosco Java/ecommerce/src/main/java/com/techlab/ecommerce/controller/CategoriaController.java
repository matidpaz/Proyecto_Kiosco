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
import com.techlab.ecommerce.model.Categoria;
import com.techlab.ecommerce.service.CategoriaServicio;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaServicio service;

    public CategoriaController(CategoriaServicio service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> listarCategorias() {
        List<Categoria> lista = service.obtenerCategorias();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obteneCategoria(@PathVariable int id){
        Categoria cat = service.obtenerCategoriaPorId(id);
        return ResponseEntity.ok(cat);            
    }


    @PostMapping("")
    public String creaCategoria(@Valid @RequestBody Categoria categoria) {
        service.crearCategoria(categoria);
        return "Categoria creada exitosamente"; 
    }
    

    @PutMapping("/{id}")
    public String modificarCategoria(@PathVariable int id, @Valid @RequestBody Categoria c) {
        service.modificarCategoria(id, c);
        return "Categoria modificada exitosamente";
    }
    
    //No deberia eliminar elementos de una tabla por las restricciones de estas
    // @DeleteMapping("/{id}")
    // public String eliminarCategoria(@PathVariable int id){
    //     service.eliminarCategoria(id);
    //     return "Categoria eliminada correctamente";
    // }
}
