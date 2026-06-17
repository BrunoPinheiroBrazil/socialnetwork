package com.bruno.redesocial.dtos;

import java.time.LocalDateTime;
import com.bruno.redesocial.models.VisibilidadePostagem;
import lombok.Data;

@Data
public class PostagemResponseDTO {
  private Long id;
  private String conteudo;
  private String imagemUrl;
  private VisibilidadePostagem visibilidade;
  private LocalDateTime dataCriacao;
  private UsuarioResponseDTO autor;
}
