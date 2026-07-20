package com.techlab.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techlab.ecommerce.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
        
}