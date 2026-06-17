package com.bruno.redesocial.models;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_curtida", uniqueConstraints = {
  @UniqueConstraint(columnNames = {"usuario_id", "postagem_id"})
})
public class Curtida {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)  
  private Long id;

  @ManyToOne
  @JoinColumn(name = "usuario_id", nullable = false)
  private Usuario usuario;

  @ManyToOne
  @JoinColumn(name = "postagem_id", nullable = false)
  private Postagem postagem;

  @CreationTimestamp
  @Column(name = "data_criacao", nullable = false, updatable = false)
  private LocalDateTime dataCriacao;
}
