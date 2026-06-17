package com.bruno.redesocial.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UsuarioResponseDTO {
  private Long id;
  private String nomeCompleto;
  private String email;
  private String apelido;
  private LocalDate dataNascimento;
  private String imagemPerfil;
  private LocalDateTime dataCadastro;
}
