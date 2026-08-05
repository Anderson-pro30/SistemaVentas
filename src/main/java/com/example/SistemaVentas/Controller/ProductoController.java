package com.example.SistemaVentas.Controller;

import com.example.SistemaVentas.Entity.Producto;
import com.example.SistemaVentas.Service.ProductoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;


    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping
    public String prueba(){
        return "Controller funcionando";
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto){
        return productoService.guardarProducto(producto);
    }
}
