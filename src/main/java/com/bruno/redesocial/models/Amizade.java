package com.bruno.redesocial.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

@Data
@Entity
@Table(name = "tb_amizade", uniqueConstraints = {
  @UniqueConstraint(columnNames = {"solicitante_id", "destinatario_id"})
})
public class Amizade {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "solicitante_id", nullable = false)
  private Usuario solicitante;

  @ManyToOne
  @JoinColumn(name = "destinatario_id", nullable = false)
  private Usuario destinatario;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private StatusAmizade status;

  @CreationTimestamp
  @Column(name = "data_solicitacao", nullable = false, updatable = false)
  private LocalDateTime dataSolicitacao;
}
