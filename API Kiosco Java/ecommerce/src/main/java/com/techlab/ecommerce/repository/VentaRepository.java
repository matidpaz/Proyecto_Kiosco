package com.techlab.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techlab.ecommerce.model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Integer> {
        
}
