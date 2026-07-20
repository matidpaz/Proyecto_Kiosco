package com.techlab.ecommerce.model;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Integer idVenta;

    @Column(name = "fecha_venta", insertable = false, updatable = false)
    private LocalDateTime fechaVenta;

    @Column(name = "total")
    private BigDecimal total = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @Column(name = "pago_efectivo")
    private Boolean pagoEfectivo;

    @Column(name = "pago_virtual")
    private Boolean pagoVirtual;

    @Column(name = "fiado")
    private Boolean fiado;

    // =========================================================================
    // LA LISTA QUE NECESITÁS: Relación bidireccional con las líneas de venta
    // =========================================================================
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleVenta> lineas = new ArrayList<>();
    
    public Venta() {}
    
    public Venta(Cliente idCLiente, List<DetalleVenta> listadetalleVenta, Boolean pagoEfectivo, Boolean pagoVirtual, Boolean fiado){
        this.cliente = idCLiente;
        this.lineas = listadetalleVenta;
        this.pagoEfectivo = pagoEfectivo;
        this.pagoVirtual = pagoVirtual;
        this.fiado = fiado;
    }

    // Método utilitario profesional para ir agregando líneas a la venta cómodamente
    public void agregarLinea(DetalleVenta linea) {
        lineas.add(linea);
        linea.setVenta(this); // Setea automáticamente esta venta en la línea
    }

    // Getters y Setters
    public Integer getIdVenta() { return idVenta; }
    public void setIdVenta(Integer idVenta) { this.idVenta = idVenta; }

    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }

    public BigDecimal getTotal() {
        if (this.lineas == null || this.lineas.isEmpty()) {
            return BigDecimal.ZERO;
        } 
        return this.lineas.stream()
            .map(DetalleVenta::getSubtotal) // Extrae el subtotal de cada línea
            .reduce(BigDecimal.ZERO, BigDecimal::add); // Arranca en 0 y los va sumando; 
    }

    public void setTotal(BigDecimal total) { this.total = total; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Boolean getPagoEfectivo() { return pagoEfectivo; }
    public void setPagoEfectivo(Boolean pagoEfectivo) { this.pagoEfectivo = pagoEfectivo; }

    public Boolean getPagoVirtual() { return pagoVirtual; }
    public void setPagoVirtual(Boolean pagoVirtual) { this.pagoVirtual = pagoVirtual; }

    public List<DetalleVenta> getLineas() { return lineas; }
    public void setLineas(List<DetalleVenta> lineas) { this.lineas = lineas; }

    public Boolean getFiado() { return fiado; }
    public void setFiado(Boolean fiado) { this.fiado = fiado; }

    public void actualizarEstado() {
        if (this.fechaVenta == null) {
            this.fechaVenta = LocalDateTime.now();
        }
    // 1. Recalcula el total sumando los subtotales de las líneas actuales
        if (this.lineas != null && !this.lineas.isEmpty()) {
            this.total = this.lineas.stream()
                    .map(DetalleVenta::getSubtotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        } else {
            this.total = BigDecimal.ZERO;
        }
    }
}