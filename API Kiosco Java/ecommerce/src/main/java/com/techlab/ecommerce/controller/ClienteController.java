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

import com.techlab.ecommerce.model.Cliente;
import com.techlab.ecommerce.service.ClienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService service;

    public ClienteController(ClienteService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        List<Cliente> lista = service.obtenerClientes();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerCliente(@PathVariable int id){
        Cliente cliente = service.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);            
    }


    @PostMapping("")
    public String creaCliente(@Valid @RequestBody Cliente cliente) {
        service.crearCliente(cliente);
        return "Cliente creado exitosamente"; 
    }
    

    @PutMapping("/{id}")
    public String modificarCliente(@PathVariable int id, @Valid @RequestBody Cliente c) {
        service.modificarCliente(id, c);
        return "Cliente modificado exitosamente";
    }
    
    //No deberia eliminar elementos de una tabla por las restricciones de estas
    // @DeleteMapping("/{id}")
    // public String eliminarCliente(@PathVariable int id){
    //     service.eliminarCliente(id);
    //     return "Cliente eliminado correctamente";
    // }
}
