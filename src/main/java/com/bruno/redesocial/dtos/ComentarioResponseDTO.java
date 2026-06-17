package com.bruno.redesocial.dtos;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ComentarioResponseDTO {
  private Long id;
  private String texto;
  private LocalDateTime dataCriacao;
  private UsuarioResponseDTO autor;
}
