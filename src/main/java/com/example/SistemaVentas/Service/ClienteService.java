package com.example.SistemaVentas.Service;

import com.example.SistemaVentas.Entity.Cliente;
import com.example.SistemaVentas.Repository.ClienteRepository;


import java.util.List;

public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente guardarCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarClientes(){
        return clienteRepository.findAll();
    }
}
