package com.bruno.redesocial.models;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_postagem")
public class Postagem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "autor_id", nullable = false)
  private Usuario autor;
  
  @Column(columnDefinition = "TEXT", nullable = false)
  private String conteudo;

  @Column(name = "imagem_url", length = 512)
  private String imagemUrl;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private VisibilidadePostagem visibilidade;

  @CreationTimestamp
  @Column(name = "data_criacao", nullable = false, updatable = false)
  private LocalDateTime dataCriacao;
}
