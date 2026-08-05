package com.example.SistemaVentas.Controller;

import com.example.SistemaVentas.Entity.Producto;
import com.example.SistemaVentas.Service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;


    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping("/listar")
    public List<Producto> listarProductos(){
        return productoService.listarProductos();
    }


    @PostMapping("/guardar")
    public Producto crearProducto(@RequestBody Producto producto){
        return productoService.guardarProducto(producto);
    }
}
