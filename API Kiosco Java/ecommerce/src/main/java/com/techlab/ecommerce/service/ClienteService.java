package com.techlab.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techlab.ecommerce.exeption.ClienteNoEncontradoException;
import com.techlab.ecommerce.model.Cliente;
import com.techlab.ecommerce.repository.ClienteRepository;

@Service
public class ClienteService {
    private ClienteRepository repository;

    public ClienteService(ClienteRepository repository){
        this.repository = repository;
    }

    public List<Cliente> obtenerClientes(){
        return repository.findAll();
    }

    public Cliente crearCliente(Cliente c){
            return repository.save(c);   
    }

    public Cliente obtenerClientePorId(int id){
        return repository.findById(id)
                            .orElseThrow(() -> new ClienteNoEncontradoException("El cliente especificado no se encuentra"));
    }

    public void eliminarCliente(int id){
        Cliente c = obtenerClientePorId(id);
        repository.delete(c);
    }

    public Cliente modificarCliente(int id, Cliente datos){
        Cliente c = obtenerClientePorId(id);

        c.setNombre(datos.getNombre());
        c.setApellido(datos.getApellido());
        c.setPoseeDeuda(datos.getPoseeDeuda());
        c.setDeuda(datos.getDeuda());

        return repository.save(c);
    }
}
