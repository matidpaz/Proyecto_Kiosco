package com.techlab.ecommerce.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.techlab.ecommerce.DTOs.Response.Request.VentaRequestDTO;
import com.techlab.ecommerce.DTOs.Response.Response.VentaDetalleResponseDTO;
import com.techlab.ecommerce.DTOs.Response.Response.VentaResponseDTO;
import com.techlab.ecommerce.service.VentaServicio;

import java.util.List;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    private final VentaServicio servicio;

    public VentaController(VentaServicio servicio){
        this.servicio = servicio;
    }

    @GetMapping
    public ResponseEntity<List<VentaResponseDTO>> listarTodos() {
        List<VentaResponseDTO> lista = servicio.getListarTodos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaDetalleResponseDTO> obteneVenta(@PathVariable int id){
        VentaDetalleResponseDTO venta = servicio.buscarVenta(id);
        return ResponseEntity.ok(venta);            
    }

    @PostMapping("")
    public String crearVenta(@Valid @RequestBody VentaRequestDTO ventaRequest) {
        servicio.crearVenta(ventaRequest.getIdCliente(), ventaRequest.getLineas(), ventaRequest.getPagoEfectivo(), ventaRequest.getPagoVirtual(), ventaRequest.getFiado());
        return "Venta creada con exito";
    }


    // @PutMapping("/{id}")
    // public ResponseEntity<Venta> modificarPedido(@PathVariable int id, @Valid @RequestBody List<DetalleVenta> listLineaPedido) {
    //     Venta ventaActualizada = servicio.modificarPedido(id, listLineaPedido);
    //     return ResponseEntity.ok(ventaActualizada);
    // }


    // @DeleteMapping("/{id}")
    // public ResponseEntity<Void> eliminar(@PathVariable int id) {
    //     servicio.eliminarPedido(id);
    //     return ResponseEntity.noContent().build();
    // }
}