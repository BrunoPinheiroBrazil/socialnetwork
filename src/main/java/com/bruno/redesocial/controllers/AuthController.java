package com.bruno.redesocial.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.bruno.redesocial.api.AuthApi;
import com.bruno.redesocial.dtos.LoginRequestDTO;
import com.bruno.redesocial.dtos.LoginResponseDTO;
import com.bruno.redesocial.repositories.UsuarioRepository;
import com.bruno.redesocial.security.TokenService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthApi{
  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;
  private final TokenService tokenService;

  @Override
  public ResponseEntity<LoginResponseDTO> efetuarLogin(LoginRequestDTO dto) {
    var usuarioOpt = usuarioRepository.findByEmail(dto.getEmail());
    
    if(usuarioOpt.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas.");
    }

    var usuario = usuarioOpt.get();
    
    if(passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
      String token = tokenService.gerarToken(usuario);
      return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas.");
  }
}
