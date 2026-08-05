package com.example.SistemaVentas.Service;

import com.example.SistemaVentas.Entity.DetalleCompra;
import com.example.SistemaVentas.Repository.DetalleCompraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleCompraService {

    private final DetalleCompraRepository detalleCompraRepository;


    public DetalleCompraService(DetalleCompraRepository detalleCompraRepository) {
        this.detalleCompraRepository = detalleCompraRepository;
    }

    public DetalleCompra guardarDetalleCompra (DetalleCompra detalleCompra){
        return detalleCompraRepository.save(detalleCompra);
    }

    public List<DetalleCompra> listarDetalleCompras(){
        return detalleCompraRepository.findAll();
    }
}
