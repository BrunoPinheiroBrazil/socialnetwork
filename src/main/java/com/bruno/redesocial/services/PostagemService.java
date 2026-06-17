package com.bruno.redesocial.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bruno.redesocial.dtos.PostagemRequestDTO;
import com.bruno.redesocial.dtos.PostagemResponseDTO;
import com.bruno.redesocial.dtos.UsuarioResponseDTO;
import com.bruno.redesocial.models.Postagem;
import com.bruno.redesocial.repositories.PostagemRepository;
import com.bruno.redesocial.repositories.UsuarioRepository;

@Service
public class PostagemService {
  @Autowired
  private PostagemRepository postagemRepository;

  @Autowired
  private UsuarioRepository usuarioRepository;

  public PostagemResponseDTO criarPostagem(PostagemRequestDTO dto, String emailAutor) {
    var autor = usuarioRepository.findByEmail(emailAutor)
      .orElseThrow(() -> new RuntimeException("Autor não encontrado"));

    var postagem = new Postagem();
    postagem.setConteudo(dto.getConteudo());
    postagem.setImagemUrl(dto.getImagemUrl());
    postagem.setVisibilidade(dto.getVisibilidade());
    postagem.setAutor(autor);

    var postagemSalva = postagemRepository.save(postagem);

    return mapearParaDTO(postagemSalva);
  }

  private PostagemResponseDTO mapearParaDTO(Postagem postagem) {
    var autor = postagem.getAutor();

    var autorDTO = UsuarioResponseDTO.builder()
        .id(autor.getId())
        .nomeCompleto(autor.getNomeCompleto())
        .apelido(autor.getApelido())
        .imagemPerfil(autor.getImagemPerfil())
        .build();

    var dto = PostagemResponseDTO.builder()
      .id(postagem.getId())
      .conteudo(postagem.getConteudo())
      .imagemUrl(postagem.getImagemUrl())
      .visibilidade(postagem.getVisibilidade())
      .dataCriacao(postagem.getDataCriacao())
      .autor(autorDTO).build();

    return dto;
  }

  public List<PostagemResponseDTO> obterFeed(String emailUsuario) {
    var usuario = usuarioRepository.findByEmail(emailUsuario)
      .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

      var postagens = postagemRepository.findFeedParaUsuario(usuario);

      return postagens.stream()
        .map(this::mapearParaDTO)
        .toList();
  }
}
