package com.bruno.redesocial.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {
  private Long id;
  private String nomeCompleto;
  private String email;
  private String apelido;
  private LocalDate dataNascimento;
  private String imagemPerfil;
  private LocalDateTime dataCadastro;
}
