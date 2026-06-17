package com.bruno.redesocial.controllers;

import com.bruno.redesocial.dtos.UsuarioRequestDTO;
import com.bruno.redesocial.dtos.UsuarioResponseDTO;
import com.bruno.redesocial.services.UsuarioService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
  @Autowired
  private UsuarioService usuarioService;

  @PostMapping
  public ResponseEntity<UsuarioResponseDTO> cadastrar(@Valid @RequestBody UsuarioRequestDTO dto) {
    // O @Valid garante que o Spring só chama o Service se os campos cumprirem as anotações do DTO   
    UsuarioResponseDTO response = usuarioService.criarUsuario(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/buscar")
  public ResponseEntity<List<UsuarioResponseDTO>> pesquisarUsuarios(@RequestParam String termo) {
    var resultados = usuarioService.pesquisarUsuarios(termo);
    return ResponseEntity.ok(resultados);
  }
}
