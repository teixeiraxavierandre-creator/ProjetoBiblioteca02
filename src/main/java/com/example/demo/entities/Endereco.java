package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
public class Endereco {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String rua;

    private Long numero;

    private String bairro;

    private String cidade;

    private String estado;

    private String cep;

    public Endereco() {
    }

    public Endereco(Long id, String rua, Long numero, String bairro, String cidade, String estado, String cep){
        this. id = id;
        this. rua = rua;
        this. numero = numero;
        this. bairro = bairro;
        this. cidade = cidade;
        this. estado = estado;
        this. cep = cep;
    }
}
