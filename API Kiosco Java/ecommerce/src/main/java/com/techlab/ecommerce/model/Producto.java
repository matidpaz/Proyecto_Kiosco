package com.techlab.ecommerce.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

import com.techlab.ecommerce.exeption.StockInsuficienteException;

@Entity
@Table(name = "Productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Integer idProducto;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "nombre_producto")
    private String nombreProducto;

    @Column(name = "precio_lista")
    private BigDecimal precioLista;

    @Column(name = "precio_venta")
    private BigDecimal precioVenta;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "activo")
    private Boolean activo;

    // Mapeo de la relación: Un producto tiene una Categoría
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

    // Mapeo de la relación: Un producto tiene una Marca
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_marca")
    private Marca marca;

    // Constructor vacío obligatorio para JPA
    public Producto() {}

    // Getters y Setters
    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public BigDecimal getPrecioLista() {
        return precioLista;
    }

    public void setPrecioLista(BigDecimal precioLista) {
        this.precioLista = precioLista;
    }

    public BigDecimal getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(BigDecimal precioVenta) {
        this.precioVenta = precioVenta;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }
    
    public void descontarStock(Integer cantidad) {
        if (this.stock < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente. Disponible: " + this.stock + ", Solicitado: " + cantidad);
        }
        this.stock = this.stock - cantidad;
    }

    public void recontarStock(Integer cantidad) {
        this.stock = this.stock + cantidad;
    }

    // @Override
    // public String toString(){
    //     String nombreCat = (categoria != null) ? categoria.getNombreCategoria() : "sin categoria";
    //     return "ID: " + id + " | " + nombre + " | $" + precio + " | Stock: " + stock + " | Categoria: " + nombreCat;
    // }

} 