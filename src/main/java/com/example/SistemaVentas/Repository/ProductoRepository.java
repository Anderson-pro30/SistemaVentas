package com.example.SistemaVentas.Repository;

import com.example.SistemaVentas.Entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository <Producto, Long> {
}
