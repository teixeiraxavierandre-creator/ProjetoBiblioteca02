package com.example.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;

import java.util.Date;

@Entity
public class Reserva {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private Date dataReserva;

    private String status;

    private String livro;

    private String usuario;

    public Reserva() {
    }

    public Reserva(Long id, Date dataReserva, String status, String livro, String usuario) {
        this.id = id;
        this.dataReserva = dataReserva;
        this.status = status;
        this.livro = livro;
        this.usuario = usuario;
    }
}
