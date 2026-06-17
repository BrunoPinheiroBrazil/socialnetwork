package com.bruno.redesocial.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bruno.redesocial.dtos.LoginRequestDTO;
import com.bruno.redesocial.dtos.LoginResponseDTO;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.repositories.UsuarioRepository;
import com.bruno.redesocial.security.TokenService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  @Autowired
  private UsuarioRepository usuarioRepository;
  @Autowired
  private PasswordEncoder passwordEncoder;
  @Autowired
  private TokenService tokenService;

  @PostMapping("/login")
  public ResponseEntity<?> efetuarLogin(@Valid @RequestBody LoginRequestDTO dto) {
    Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(dto.getEmail());
    
    if(usuarioOpt.isEmpty()) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas.");
    }

    Usuario usuario = usuarioOpt.get();
    
    if(passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
      String token = tokenService.gerarToken(usuario);
      return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciais inválidas.");
  }
}
