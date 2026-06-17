package com.bruno.redesocial.models;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tb_usuario")
public class Usuario {
  @Id // Define como Chave Primária
  @GeneratedValue(strategy = GenerationType.IDENTITY) // O famoso Auto Increment (BIGSERIAL)
  private Long id;

  @Column(name = "nome_completo", nullable = false)
  private String nomeCompleto;

  @Column(unique = true, nullable = false)
  private String email;

  @Column(length = 50)
  private String apelido;

  @Column(name = "data_nascimento", nullable = false)
  private LocalDate dataNascimento;

  @Column(length = 128, nullable = false)
  private String senha;

  @Column(name = "imagem_perfil", length = 512)
  private String imagemPerfil;

  @CreationTimestamp // O Hibernate preenche a data e hora do servidor sozinho no INSERT
  @Column(name = "data_cadastro", nullable = false, updatable = false)
  private LocalDateTime dataCadastro;
}
