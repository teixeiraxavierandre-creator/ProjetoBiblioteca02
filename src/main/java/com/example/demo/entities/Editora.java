package com.example.demo.entities;

import jakarta.persistence.*;

@Entity

public class Editora {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    private String cnpj;
    private String endereco;
    private String telefone;

    public Editora() {
    }

    public Editora(Long id, String nome, String cnpj, String endereco, String telefone){
        this. id = id;
        this. nome = nome;
        this. cnpj = cnpj;
        this. endereco = endereco;
        this. telefone = telefone;
    }
}
