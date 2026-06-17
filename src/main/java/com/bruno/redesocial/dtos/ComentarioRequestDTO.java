package com.bruno.redesocial.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ComentarioRequestDTO {
  @NotBlank(message = "O Comentário não pode estar vazio.")
  private String texto;
}
