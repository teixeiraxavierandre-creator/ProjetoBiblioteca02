package com.example.demo.entities;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class Funcionario {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    private Integer matricula;
    private String cargo;
    private Instant dataadmissao;
    private Long salario;

    public Funcionario() {
    }

    public Funcionario(Long id, String nome, Integer matricula, String cargo, Instant dataadmissao, Long salario){
        this. id = id;
        this. nome = nome;
        this. matricula = matricula;
        this. cargo = cargo;
        this. dataadmissao = dataadmissao;
        this. salario = salario;
    }
}
