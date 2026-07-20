package com.techlab.ecommerce.service;

// import com.techlab.ecommerce.model.*;
// import com.techlab.ecommerce.repository.*;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// import java.util.ArrayList;
// import java.util.List;

// @Configuration
// public class DataSeederConfig {

//     @Bean
//     CommandLineRunner initDatabase(
//             CategoriaRepository categoriaRepo,
//             ProductoRepository productoRepo,
//             EstadoRepository estadoRepo,
//             PedidoRepository pedidoRepo) {
        
//         return args -> {
//             // =======================================================================
//             // 1. SEMILLA PARA ESTADOS
//             // =======================================================================
//             // Creamos los estados base controlando sus IDs si usás constructores limpios
//             Estado pendiente = new Estado();
//             pendiente.setEstado("Pendiente"); // O como se llame tu setter de descripción

//             Estado confirmado = new Estado();
//             confirmado.setEstado("Confirmado");

//             Estado cancelado = new Estado();
//             cancelado.setEstado("Cancelado");

//             // Guardamos y recuperamos la instancia persistida que ya viene con el ID real de la BD
//             pendiente = estadoRepo.save(pendiente);
//             confirmado = estadoRepo.save(confirmado);
//             cancelado = estadoRepo.save(cancelado);
//             // =======================================================================
//             // 2. SEMILLA PARA CATEGORÍAS
//             // =======================================================================
//             Categoria tecnologia = new Categoria("Tecnología", "Componentes y dispositivos");
//             Categoria audio = new Categoria("Audio", "Auriculares, parlantes y sonido");

//             categoriaRepo.save(tecnologia);
//             categoriaRepo.save(audio);

//             // =======================================================================
//             // 3. SEMILLA PARA PRODUCTOS
//             // =======================================================================
//             // Pasamos las categorías persistidas al constructor del producto
//             Producto mouse = new Producto("Mouse Gamer", 45000.0, 15, tecnologia);
//             Producto teclado = new Producto("Teclado Mecánico", 85000.0, 8, tecnologia);
//             Producto auriculares = new Producto("Auriculares Bluetooth", 62000.0, 20, audio);

//             productoRepo.save(mouse);
//             productoRepo.save(teclado);
//             productoRepo.save(auriculares);

//             // =======================================================================
//             // 4. SEMILLA PARA PEDIDOS Y LÍNEAS DE PEDIDO
//             // =======================================================================
//             // Creamos el primer pedido de prueba
//             Pedido pedido1 = new Pedido();
//             pedido1.setEstado(pendiente);

//             // Creamos las líneas asociando los productos guardados antes
//             LineaPedido linea1 = new LineaPedido();
//             linea1.setCantidad(2);
//             linea1.setModifyProducto(mouse);

//             LineaPedido linea2 = new LineaPedido();
//             linea2.setCantidad(1);
//             linea2.setModifyProducto(teclado);

//             // Metemos las líneas a la lista interna del pedido
//             List<LineaPedido> lineasPedido1 = new ArrayList<>();
//             lineasPedido1.add(linea1);
//             lineasPedido1.add(linea2);

//             // Usamos tu método del negocio para armar las relaciones de cascada
//             pedido1.crearPedidoNuevo(lineasPedido1);

//             // Al guardar el Pedido, gracias al CascadeType.ALL, se guardan las líneas solas
//             pedidoRepo.save(pedido1);

//             System.out.println(">> ¡Base de datos inicializada con datos semilla de prueba con éxito! <<");
//         };
//     }
// }