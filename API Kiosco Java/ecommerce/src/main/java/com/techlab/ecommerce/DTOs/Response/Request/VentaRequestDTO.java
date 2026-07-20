package com.techlab.ecommerce.DTOs.Response.Request;

import java.util.List;

import com.techlab.ecommerce.model.Cliente;
import com.techlab.ecommerce.model.DetalleVenta;

public class VentaRequestDTO {
    
    private Cliente idCliente;
    private List<DetalleVenta> lineas;
    private Boolean pagoEfectivo;
    private Boolean pagoVirtual;
    private Boolean fiado;

    // Getters y Setters
    public Cliente getIdCliente() { return idCliente; }
    public void setIdCliente(Cliente idCliente) { this.idCliente = idCliente; }
    
    public List<DetalleVenta> getLineas() { return lineas; }
    public void setLineas(List<DetalleVenta> lineas) { this.lineas = lineas; }
    
    public Boolean getPagoEfectivo() { return pagoEfectivo; }
    public void setPagoEfectivo(Boolean pagoEfectivo) { this.pagoEfectivo = pagoEfectivo; }
    
    public Boolean getPagoVirtual() { return pagoVirtual; }
    public void setPagoVirtual(Boolean pagoVirtual) { this.pagoVirtual = pagoVirtual; }
    
    public Boolean getFiado() { return fiado; }
    public void setFiado(Boolean fiado) { this.fiado = fiado; }
}
