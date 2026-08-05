package com.example.SistemaVentas.Service;

import com.example.SistemaVentas.Entity.Producto;
import com.example.SistemaVentas.Repository.ProductoRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public Producto guardarProducto(Producto producto){
        System.out.println(producto.getNombre());
        return productoRepository.save(producto);
    }

}
