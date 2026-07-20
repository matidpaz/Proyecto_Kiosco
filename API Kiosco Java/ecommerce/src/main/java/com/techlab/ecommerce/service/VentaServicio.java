package com.techlab.ecommerce.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.techlab.ecommerce.DTOs.Response.Response.DetalleVentaResponseDTO;
import com.techlab.ecommerce.DTOs.Response.Response.VentaDetalleResponseDTO;
import com.techlab.ecommerce.DTOs.Response.Response.VentaResponseDTO;
import com.techlab.ecommerce.exeption.ProductoNoEncontradoExeption;
import com.techlab.ecommerce.model.Cliente;
import com.techlab.ecommerce.model.DetalleVenta;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.model.Venta;
import com.techlab.ecommerce.repository.VentaRepository;

@Service
public class VentaServicio {
    
    private final VentaRepository repository;
    private final ProductoServicio productoServicio;

    public VentaServicio(VentaRepository repository, ProductoServicio productoServicio){
        this.repository = repository;
        this.productoServicio = productoServicio;
    }

    public List<VentaResponseDTO> getListarTodos(){
        List<Venta> listaVentas = repository.findAll();
        return listaVentas.stream().map(this::convertirAVentaResponseDTO).collect(Collectors.toList());
    }

    public VentaDetalleResponseDTO buscarVenta(int id){
        Venta ventaBuscada = repository.findById(id)
                        .orElseThrow(()-> new ProductoNoEncontradoExeption("La venta solicitada no ha sido encontrada"));//Crear exepcion especifica
        return convertirAVentaDetalleResponseDTO(ventaBuscada);
    }

    // public Venta agregarUnProductoAVenta(int id, DetalleVenta detalleVenta){
    //     Venta venta = repository.findById(id)
    //                             .orElseThrow(()-> new ProductoNoEncontradoExeption("La venta solicitada no ha sido encontrada"));//Crear exepcion especifica
    //     venta.agregarAVenta(detalleVenta);
    //     detalleVenta.getProducto().descontarStock(detalleVenta.getCantidad());
    //     return repository.save(venta);
        
    // }

    // public Venta modificarVenta(int id, List<DetalleVenta> detalleVenta){
    //     Venta venta = repository.findById(id)
    //                             .orElseThrow(()-> new ProductoNoEncontradoExeption("La venta solicitada no ha sido encontrada"));//Crear exepcion especifica
    //     venta.modificarVenta(detalleVenta);
    //     return repository.save(venta);
        
    // }

    public Venta crearVenta(Cliente idCLiente, List<DetalleVenta> listadetalleVenta, Boolean pagoEfectivo, Boolean pagoVirtual, Boolean fiado) {
        Venta ventaNueva = new Venta(idCLiente,listadetalleVenta,pagoEfectivo,pagoVirtual,fiado);
        //ventaNueva.crearVentaNueva();
        for (DetalleVenta detalleVenta : listadetalleVenta) {
            Producto producto = productoServicio.buscarProductoId(detalleVenta.getProducto().getIdProducto());            
            producto.descontarStock(detalleVenta.getCantidad());
            detalleVenta.setProducto(producto);
            detalleVenta.setPrecioUnitario(producto.getPrecioVenta());
            //detalleVenta.setSubtotal(producto.getPrecioVenta().multiply(BigDecimal.valueOf(detalleVenta.getCantidad())));
            detalleVenta.setVenta(ventaNueva);
            //ventaNueva.getLineas().add(detalleVenta);
        }
        ventaNueva.actualizarEstado();
        return repository.save(ventaNueva);
    }

    private VentaResponseDTO convertirAVentaResponseDTO(Venta venta) {
        VentaResponseDTO dto = new VentaResponseDTO();
        dto.setIdVenta(venta.getIdVenta());
        dto.setFechaVenta(venta.getFechaVenta());
        dto.setCliente(venta.getCliente().getNombre() + " " + venta.getCliente().getApellido());
        dto.setPagoEfectivo(venta.getPagoEfectivo());
        dto.setPagoVirtual(venta.getPagoVirtual());
        dto.setFiado(venta.getFiado());
        dto.setTotal(venta.getTotal());
        return dto;
    }

    private VentaDetalleResponseDTO convertirAVentaDetalleResponseDTO(Venta venta) {
        VentaDetalleResponseDTO dto = new VentaDetalleResponseDTO();
        dto.setIdVenta(venta.getIdVenta());
        dto.setFechaVenta(venta.getFechaVenta());
        dto.setCliente(venta.getCliente().getNombre() + " " + venta.getCliente().getApellido());
        dto.setPagoEfectivo(venta.getPagoEfectivo());
        dto.setPagoVirtual(venta.getPagoVirtual());
        dto.setFiado(venta.getFiado());
        dto.setTotal(venta.getTotal());
        //dto.setLineas(venta.getLineas().stream().map(linea));
        dto.setLineas( venta.getLineas().stream()
                .map(linea -> {
                    DetalleVentaResponseDTO lineaDTO = new DetalleVentaResponseDTO();
                    lineaDTO.setIdDetalle(linea.getIdDetalle());
                    lineaDTO.setProducto(linea.getProducto().getNombreProducto());
                    lineaDTO.setCantidad(linea.getCantidad());
                    lineaDTO.setPrecioUnitario(linea.getPrecioUnitario());
                    lineaDTO.setSubtotal(linea.getSubtotal());
                    return lineaDTO;
                })
                .collect(Collectors.toList()));
        return dto;
    }
}
