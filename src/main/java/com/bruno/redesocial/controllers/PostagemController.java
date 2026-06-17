package com.bruno.redesocial.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bruno.redesocial.dtos.ComentarioRequestDTO;
import com.bruno.redesocial.dtos.ComentarioResponseDTO;
import com.bruno.redesocial.dtos.PostagemRequestDTO;
import com.bruno.redesocial.dtos.PostagemResponseDTO;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.services.InteracaoService;
import com.bruno.redesocial.services.PostagemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/postagens")
public class PostagemController {
  @Autowired
  private PostagemService postagemSvc;
  @Autowired
  private InteracaoService interacaoSvc;

  @PostMapping
  public ResponseEntity<PostagemResponseDTO> criarPostagem(
    @Valid @RequestBody PostagemRequestDTO dto,
    @AuthenticationPrincipal Usuario usuarioLogado) {
      var response = postagemSvc.criarPostagem(dto, usuarioLogado.getEmail());
      return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/feed")
  public ResponseEntity<List<PostagemResponseDTO>> obterFeed(
    @AuthenticationPrincipal Usuario usuarioLogado
  ){
    var feed = postagemSvc.obterFeed(usuarioLogado.getEmail());
    return ResponseEntity.ok(feed);
  }

  @PostMapping("/{id}/curtir")
  public ResponseEntity<String> curtirPostagem(
    @PathVariable Long id,
    @AuthenticationPrincipal Usuario usuarioLogado
  ){
    interacaoSvc.curtirPostagem(id, usuarioLogado.getEmail());
    return ResponseEntity.status(HttpStatus.CREATED).body("Postagem curtida com sucesso!");
  }

  @PostMapping("/{id}/comentar")
  public ResponseEntity<ComentarioResponseDTO> comentarPostagem(
    @PathVariable Long id,
    @Valid @RequestBody ComentarioRequestDTO dto,
    @AuthenticationPrincipal Usuario usuarioLogado
  ){
    var response = interacaoSvc.comentarPostagem(id, usuarioLogado.getEmail(), dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }
}
