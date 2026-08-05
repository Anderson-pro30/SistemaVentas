package com.example.SistemaVentas.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private LocalDate fecha;
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;


}
