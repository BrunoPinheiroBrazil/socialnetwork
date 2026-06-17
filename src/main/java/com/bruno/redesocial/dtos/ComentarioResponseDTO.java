package com.bruno.redesocial.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComentarioResponseDTO {
  private Long id;
  private String texto;
  private LocalDateTime dataCriacao;
  private UsuarioResponseDTO autor;
}
