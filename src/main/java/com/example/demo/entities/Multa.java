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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getValor() {
        return valor;
    }

    public void setValor(Long valor) {
        this.valor = valor;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Date getDataGeracao() {
        return dataGeracao;
    }

    public void setDataGeracao(Date dataGeracao) {
        this.dataGeracao = dataGeracao;
    }
}
