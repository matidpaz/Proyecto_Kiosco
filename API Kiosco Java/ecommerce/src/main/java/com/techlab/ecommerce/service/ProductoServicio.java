package com.techlab.ecommerce.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.techlab.ecommerce.model.DetalleVenta;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.repository.ProductoRepository;

import com.techlab.ecommerce.exeption.ProductoNoEncontradoExeption;




@Service // Le dice a spring que esta clase es un servicio, para que este la pueda gestionar automaticamente. Sin esto no sabe que es un servicio y no puede inyectarla
public class ProductoServicio{
    private final ProductoRepository repository;
    

    public ProductoServicio(ProductoRepository repository){
        this.repository = repository;
    }
    
    public Producto agregarProducto(Producto p){
            return repository.save(p);   
    }

    public Producto buscarProductoId(int id){
        return repository.findById(id)
                        .orElseThrow(() -> new ProductoNoEncontradoExeption("El producto especificado no se encuentra"));
    }

    public void eliminarProducto(int id){
        Producto p = buscarProductoId(id);
        repository.delete(p);
    }

    public Producto modificarProducto(int id, Producto datos){
        Producto p = buscarProductoId(id);

        p.setCodigo(datos.getCodigo());
        p.setNombreProducto(datos.getNombreProducto());
        p.setPrecioLista(datos.getPrecioLista());
        p.setPrecioVenta(datos.getPrecioVenta());
        p.setDescripcion(datos.getDescripcion());
        p.setStock(datos.getStock());
        p.getCategoria().setIdCategoria(datos.getCategoria().getIdCategoria());
        p.setActivo(datos.getActivo());
        p.getMarca().setIdMarca(datos.getMarca().getIdMarca());

        return repository.save(p);
    }

    public List<Producto> getListaProductos(){
        return repository.findAll();
    }
    
    public void recontarStock(List<DetalleVenta> listaDetalleVenta) {
        for (DetalleVenta detalleVenta : listaDetalleVenta) {
            Producto producto = detalleVenta.getProducto();
            producto.setStock(producto.getStock() + detalleVenta.getCantidad());
            repository.save(producto);
        }
    }
}   
    
