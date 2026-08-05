package com.example.SistemaVentas.Controller;


import com.example.SistemaVentas.Entity.Compra;
import com.example.SistemaVentas.Service.CompraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compras")
public class CompraController {
    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping("/guardar")
    public Compra crearCompra(@RequestBody Compra compra){
        return compraService.guardarCompra(compra);

    }

    @GetMapping("/listar")
    public List<Compra> listarCompras(){
        return compraService.listarCompras();
    }
}
