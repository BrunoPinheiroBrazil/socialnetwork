package com.bruno.redesocial.controllers;

import com.bruno.redesocial.api.UsuariosApi;
import com.bruno.redesocial.dtos.UsuarioRequestDTO;
import com.bruno.redesocial.dtos.UsuarioResponseDTO;
import com.bruno.redesocial.services.UsuarioService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UsuarioController implements UsuariosApi {

  private final UsuarioService usuarioService;

  @Override
  public ResponseEntity<UsuarioResponseDTO> cadastrar(UsuarioRequestDTO dto) {
    var response = usuarioService.criarUsuario(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @Override
  public ResponseEntity<List<UsuarioResponseDTO>> pesquisarUsuarios(String termo) {
    var resultados = usuarioService.pesquisarUsuarios(termo);
    return ResponseEntity.ok(resultados);
  }
}
