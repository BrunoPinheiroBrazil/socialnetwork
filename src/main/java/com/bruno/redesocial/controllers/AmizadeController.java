package com.bruno.redesocial.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bruno.redesocial.dtos.AmizadeResponseDTO;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.services.AmizadeService;

@RestController
@RequestMapping("/api/amizades")
public class AmizadeController {
  @Autowired
  private AmizadeService amizadeService;

  @PostMapping("/convite/{destinatarioId}")
  public ResponseEntity<AmizadeResponseDTO> enviarConvite(
    @PathVariable Long destinatarioId,
    @AuthenticationPrincipal Usuario usuarioLogado) {
      AmizadeResponseDTO response = amizadeService.enviarConvite(usuarioLogado.getEmail(), destinatarioId);
      return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}/aceitar")
  public ResponseEntity<AmizadeResponseDTO> aceitarConvite(
    @PathVariable Long id,
    @AuthenticationPrincipal Usuario usuarioLogado) {
      AmizadeResponseDTO response = amizadeService.aceitarConvite(id, usuarioLogado.getEmail());
      return ResponseEntity.ok(response);
  }
}
