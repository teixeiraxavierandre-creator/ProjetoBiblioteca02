package com.example.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity

public class Usuario {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    private String cpf;
    private String endereco;
    private String telefone;
    private String email;
    private Instant dataCadastro;
    private Integer emprestimosAtivos;

    public Usuario(){

    }

    public Usuario(Long id, String nome, String cpf, String endereco, Instant dataCadastro, String telefone, String email, Integer emprestimosAtivos) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
        this.dataCadastro = dataCadastro;
        this.emprestimosAtivos = emprestimosAtivos;
    }
}
