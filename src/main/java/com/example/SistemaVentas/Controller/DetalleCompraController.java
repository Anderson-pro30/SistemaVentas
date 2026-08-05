package com.example.SistemaVentas.Controller;


import com.example.SistemaVentas.Entity.DetalleCompra;
import com.example.SistemaVentas.Service.DetalleCompraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/detalles")
public class DetalleCompraController {

    private final DetalleCompraService detalleCompraService;


    public DetalleCompraController(DetalleCompraService detalleCompraService) {
        this.detalleCompraService = detalleCompraService;
    }

    @PostMapping("/guardar")
    public DetalleCompra guardarDetalle(@RequestBody DetalleCompra detalleCompra){
        return detalleCompraService.guardarDetalleCompra(detalleCompra);
    }

    @GetMapping("/listar")
    public List<DetalleCompra> listarDetalles(){
        return detalleCompraService.listarDetalleCompras();
    }
}
