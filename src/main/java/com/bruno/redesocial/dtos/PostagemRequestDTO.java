package com.bruno.redesocial.dtos;

import com.bruno.redesocial.models.VisibilidadePostagem;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PostagemRequestDTO {
  @NotBlank(message = "A postagem não pode ser vazia.")
  private String conteudo;

  private String imagemUrl;

  @NotNull(message = "A visibilidade é obrigatória! (PUBLICO ou PRIVADO)")
  private VisibilidadePostagem visibilidade;
}
