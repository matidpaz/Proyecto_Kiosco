package com.techlab.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.ecommerce.exeption.CategoriaNoEncontradaException;
import com.techlab.ecommerce.model.Categoria;
import com.techlab.ecommerce.repository.CategoriaRepository;

@Service
public class CategoriaServicio {
    private CategoriaRepository repository;

    public CategoriaServicio(CategoriaRepository repository){
        this.repository = repository;
    }

    public List<Categoria> obtenerCategorias(){
        return repository.findAll();
    }

    public Categoria crearCategoria(Categoria c){
            return repository.save(c);   
    }

    public Categoria obtenerCategoriaPorId(int id){
        return repository.findById(id)
                            .orElseThrow(() -> new CategoriaNoEncontradaException("La categoria especificada no se encuentra"));
    }

    public void eliminarCategoria(int id){
        Categoria c = obtenerCategoriaPorId(id);
        repository.delete(c);
    }

    public Categoria modificarCategoria(int id, Categoria datos){
        Categoria c = obtenerCategoriaPorId(id);

        c.setNombreCategoria(datos.getNombreCategoria());

        return repository.save(c);
    }
}
