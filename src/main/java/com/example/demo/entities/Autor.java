package com.example.demo.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity


public class Autor {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nome;
    private String nacionalidade;
    private Date dataNascimento;
    private String biografia;

    public Autor(){
    }

    public Autor(Long id, String nome, String nacionalidade, Date dataNascimento, String biografia){
        this. id = id;
        this. nome = nome;
        this. nacionalidade = nacionalidade;
        this. dataNascimento = dataNascimento;
        this. biografia = biografia;
    }

    public Long getId(){
        return id;
    }
    public void setId(){
        this.id = id;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(){
        this.nome = nome;
    }

    public String getNacionalidade(){
        return nacionalidade;
    }
    public void setDataNascimento(){
        this.dataNascimento = dataNascimento;
    }

    public String getBiografia(){
        return biografia;
    }
    public void setBiografia(){
        this. biografia = biografia;
    }
}
