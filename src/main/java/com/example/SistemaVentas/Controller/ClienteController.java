package com.example.SistemaVentas.Controller;

import com.example.SistemaVentas.Entity.Cliente;
import com.example.SistemaVentas.Service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;


    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping("/guardar")
    public Cliente crearCliente( @RequestBody Cliente cliente){
        return clienteService.guardarCliente(cliente);

    }

    @GetMapping("/listar")
    public List<Cliente> listarClientes(){
        return clienteService.listarClientes();
    }
}
