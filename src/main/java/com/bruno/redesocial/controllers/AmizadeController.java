package com.bruno.redesocial.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bruno.redesocial.api.AmizadesApi;
import com.bruno.redesocial.dtos.AmizadeResponseDTO;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.services.AmizadeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AmizadeController implements AmizadesApi {
  private final AmizadeService amizadeService;

  private String getEmailUsuarioLogado() {
    var authentication = SecurityContextHolder.getContext().getAuthentication();
    var usuario = (Usuario) authentication.getPrincipal();
    return usuario.getEmail();
  }

  @Override
  public ResponseEntity<AmizadeResponseDTO> enviarConvite(Long destinatarioId) {
      var emailUsuarioLogado = getEmailUsuarioLogado();
      AmizadeResponseDTO response = amizadeService.enviarConvite(emailUsuarioLogado, destinatarioId);
      return ResponseEntity.ok(response);
  }

  @Override
  public ResponseEntity<AmizadeResponseDTO> aceitarConvite(Long id) {
      var emailUsuarioLogado = getEmailUsuarioLogado();
      AmizadeResponseDTO response = amizadeService.aceitarConvite(id, emailUsuarioLogado);
      return ResponseEntity.ok(response);
  }
}
