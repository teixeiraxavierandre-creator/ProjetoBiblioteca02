package com.example.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class Emprestimo {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private Instant dataemprestimo;
    private Instant datadevolucaoprevista;
    private Instant datadevolucaoreal;
    private String status;
    private String livro;
    private String usuario;

    public Emprestimo() {
    }

    public Emprestimo(Long id, Instant dataemprestimo, Instant datadevolucaoprevista, Instant datadevolucaoreal, String status, String livro, String usuario){
        this. id = id;
        this. dataemprestimo = dataemprestimo;
        this. datadevolucaoprevista = datadevolucaoprevista;
        this. datadevolucaoreal = datadevolucaoreal;
        this. status = status;
        this. livro = livro;
        this. usuario = usuario;
    }
}
