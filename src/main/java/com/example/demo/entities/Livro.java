package com.example.demo.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class Livro {

    @Id
    @Column(length = 11)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String titulo;
    private String descricao;
    private Double preco;
    private Instant dataPublicacao;
    private String autor;
    private String editora;
    private Instant anopublicacao;
    private Long isbn;
    private String genero;
    private Long quantidadeexemplares;
    private Long exemplaresdisponiveis;

    public Livro() {
    }

    public Livro(Long id, String titulo, String descricao, Double preco, Instant dataPublicacao, String autor, String editora, Instant anopublicacao, Long isbn, String genero, Long quantidadeexemplares, Long exemplaresdisponiveis){
        this. id = id;
        this. titulo = titulo;
        this. descricao = descricao;
        this. preco = preco;
        this. dataPublicacao = dataPublicacao;
        this. autor = autor;
        this. editora = editora;
        this. anopublicacao = anopublicacao;
        this. isbn = isbn;
        this. genero = genero;
        this. quantidadeexemplares = quantidadeexemplares;
        this. exemplaresdisponiveis = exemplaresdisponiveis;
    }

}
