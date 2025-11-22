package com.example.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;

import java.util.Date;

@Entity

public class Multa {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private Long valor;

    private String motivo;

    private Date dataGeracao;

    public Multa() {
    }

    public Multa(Long id, Long valor, String motivo, Date dataGeracao) {
        this.id = id;
        this.valor = valor;
        this.motivo = motivo;
        this.dataGeracao = dataGeracao;
    }
}
