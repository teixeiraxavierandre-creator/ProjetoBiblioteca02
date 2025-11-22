package com.example.demo.entities;

import jakarta.persistence.*;

@Entity

public class Categoria {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String nome;

    private String descricao;

    private String livros;


    public Categoria() {
    }

    public  Categoria(Long id, String descricao, String livros){
        this. id = id;
        this. descricao = descricao;
        this. livros = livros;
    }
}

