package com.bruno.redesocial.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UsuarioRequestDTO {
  @NotBlank(message = "O nome é obrigatório")
  @Size(max = 255, message = "O nome não pode exceder 255 caracteres")
  private String nomeCompleto;

  @NotBlank(message = "O e-mail é obrigatório")
  @Email(message = "Formato de e-mail inválido")
  private String email;

  @Size(max = 50, message = "O apelido não pode exceder 50 caracteres")
  private String apelido;

  @NotNull(message = "A data de nascimento é obrigatória")
  private LocalDate dataNascimento;

  @NotBlank(message = "A senha é obrigatória")
  @Size(max = 128)
  private String senha;

  @Size(max = 512)
  private String imagemPerfil;
}
