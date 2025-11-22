package com.example.demo.entities;

import jakarta.persistence.*;

@Entity

public class Biblioteca {

   @Id
   @Column(length = 11)
   @GeneratedValue(strategy = GenerationType.IDENTITY)

   private Long id;
   private String endereco;
   private String telefone;
   private String listadelivros;
   private String listadeusuarios;
   private String funcionarios;

   public Biblioteca() {
   }

   public Biblioteca(Long id, String endereco, String telefone, String listadelivros, String funcionarios) {
      this.endereco = endereco;
      this.telefone = telefone;
      this.listadelivros = listadelivros;
      this.funcionarios = funcionarios;
   }
}
