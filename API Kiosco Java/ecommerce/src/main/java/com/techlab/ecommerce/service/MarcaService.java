package com.techlab.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.ecommerce.exeption.MarcaNoEncontradaException;
import com.techlab.ecommerce.model.Marca;
import com.techlab.ecommerce.repository.MarcaRepository;

@Service
public class MarcaService {
    private MarcaRepository repository;

    public MarcaService(MarcaRepository repository){
        this.repository = repository;
    }

    public List<Marca> obtenerMarcas(){
        return repository.findAll();
    }

    public Marca crearMarca(Marca m){
            return repository.save(m);   
    }

    public Marca obtenerMarcaPorId(int id){
        return repository.findById(id)
                            .orElseThrow(() -> new MarcaNoEncontradaException("La marca especificada no se encuentra"));
    }

    public void eliminarMarca(int id){
        Marca m = obtenerMarcaPorId(id);
        repository.delete(m);
    }

    public Marca modificarMarca(int id, Marca datos){
        Marca m = obtenerMarcaPorId(id);

        m.setNombreMarca(datos.getNombreMarca());
        m.setActivo(datos.getActivo());

        return repository.save(m);
    }
}