package com.bruno.redesocial.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RestController;

import com.bruno.redesocial.api.PostagensApi;
import com.bruno.redesocial.dtos.ComentarioRequestDTO;
import com.bruno.redesocial.dtos.ComentarioResponseDTO;
import com.bruno.redesocial.dtos.PostagemRequestDTO;
import com.bruno.redesocial.dtos.PostagemResponseDTO;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.services.InteracaoService;
import com.bruno.redesocial.services.PostagemService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PostagemController implements PostagensApi {
  private final PostagemService postagemSvc;
  private final InteracaoService interacaoSvc;

  private String getEmailUsuarioLogado() {
    var authentication = SecurityContextHolder.getContext().getAuthentication();
    var usuario = (Usuario) authentication.getPrincipal();
    return usuario.getEmail();
  }

  @Override
  public ResponseEntity<PostagemResponseDTO> criarPostagem(PostagemRequestDTO dto) {
    var response = postagemSvc.criarPostagem(dto, getEmailUsuarioLogado());
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @Override
  public ResponseEntity<List<PostagemResponseDTO>> obterFeed() {
    var feed = postagemSvc.obterFeed(getEmailUsuarioLogado());
    return ResponseEntity.ok(feed);
  }

  @Override
  public ResponseEntity<String> curtirPostagem(Long id) {
    interacaoSvc.curtirPostagem(id, getEmailUsuarioLogado());
    return ResponseEntity.status(HttpStatus.CREATED).body("Postagem curtida com sucesso!");
  }

  @Override
  public ResponseEntity<ComentarioResponseDTO> comentarPostagem(Long id, ComentarioRequestDTO dto) {
    var response = interacaoSvc.comentarPostagem(id, getEmailUsuarioLogado(), dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }
}
