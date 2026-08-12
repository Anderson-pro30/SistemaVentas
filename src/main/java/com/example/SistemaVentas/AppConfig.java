package com.example.SistemaVentas;

import com.example.SistemaVentas.Repository.ClienteRepository;
import com.example.SistemaVentas.Repository.CompraRepository;
import com.example.SistemaVentas.Repository.DetalleCompraRepository;
import com.example.SistemaVentas.Repository.ProductoRepository;
import com.example.SistemaVentas.Service.ClienteService;
import com.example.SistemaVentas.Service.CompraService;
import com.example.SistemaVentas.Service.DetalleCompraService;
import com.example.SistemaVentas.Service.ProductoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public ProductoService productoService (ProductoRepository productoRepository){
        return new ProductoService(productoRepository);
    }

    @Bean
    public ClienteService clienteService (ClienteRepository clienteRepository){
        return new ClienteService(clienteRepository);
    }

    @Bean
    public CompraService compraService(CompraRepository compraRepository){
        return new CompraService(compraRepository);
    }

    @Bean
    public DetalleCompraService detalleCompraService (DetalleCompraRepository detalleCompraRepository){
        return new DetalleCompraService(detalleCompraRepository);
    }
}
