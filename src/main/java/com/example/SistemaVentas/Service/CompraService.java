package com.example.SistemaVentas.Service;


import com.example.SistemaVentas.Entity.Compra;
import com.example.SistemaVentas.Repository.CompraRepository;

import java.util.List;


public class CompraService {

    private final CompraRepository compraRepository;

    public CompraService(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    public Compra guardarCompra(Compra compra){
        return compraRepository.save(compra);
    }

    public List<Compra> listarCompras(){
        return compraRepository.findAll();
    }



}
