package com.example.SistemaVentas.Repository;

import com.example.SistemaVentas.Entity.Cliente;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository <Cliente, Long> {
}
