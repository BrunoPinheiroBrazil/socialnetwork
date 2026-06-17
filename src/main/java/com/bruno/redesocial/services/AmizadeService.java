package com.bruno.redesocial.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bruno.redesocial.dtos.AmizadeResponseDTO;
import com.bruno.redesocial.dtos.UsuarioResponseDTO;
import com.bruno.redesocial.models.Amizade;
import com.bruno.redesocial.models.StatusAmizade;
import com.bruno.redesocial.repositories.AmizadeRepository;
import com.bruno.redesocial.repositories.UsuarioRepository;

@Service
public class AmizadeService {
  @Autowired
  private AmizadeRepository amizadeRepository;
  
  @Autowired
  private UsuarioRepository usuarioRepository;

  public AmizadeResponseDTO enviarConvite(String emailSolicitante, Long destinararioId) {
    var solicitante = usuarioRepository.findByEmail(emailSolicitante)
      .orElseThrow(() -> new RuntimeException("Solicitante não encontrado."));

      var destinatario = usuarioRepository.findById(destinararioId)
      .orElseThrow(() -> new RuntimeException("Destinatário não encontrado."));

      if(solicitante.getId().equals(destinatario.getId())) {
        throw new RuntimeException("Não é possível enviar convite para si mesmo.");
      }

      Optional<Amizade> amizadeExistente = amizadeRepository.findByUsuarios(solicitante, destinatario);

      if(amizadeExistente.isPresent()) {
        throw new RuntimeException("Já existe um convite ou amizade entre os usuários informados.");
      }

      var novaAmizade = new Amizade();
      novaAmizade.setSolicitante(solicitante);
      novaAmizade.setDestinatario(destinatario);
      novaAmizade.setStatus(StatusAmizade.PENDENTE);

      var amizadeSalva = amizadeRepository.save(novaAmizade);

      return mapearDTO(amizadeSalva);
  }

  public AmizadeResponseDTO aceitarConvite(Long amizadeId, String emailLogado) {
    var amizade = amizadeRepository.findById(amizadeId)
      .orElseThrow(() -> new RuntimeException("Convite de amizade não encontrado."));

    if(!amizade.getDestinatario().getEmail().equals(emailLogado)) {
      throw new RuntimeException("Apenas o destinatário do convite pode aceitá-lo.");
    }

    if(amizade.getStatus() == StatusAmizade.ACEITO) {
      throw new RuntimeException("Este convite já foi aceito.");
    }

    amizade.setStatus(StatusAmizade.ACEITO);
    var amizadeAtualizada = amizadeRepository.save(amizade);

    return mapearDTO(amizadeAtualizada);
  }

  private AmizadeResponseDTO mapearDTO(Amizade amizade) {

    var solicitanteDto =  UsuarioResponseDTO.builder()
        .id(amizade.getSolicitante().getId())
        .nomeCompleto(amizade.getSolicitante().getNomeCompleto())
        .apelido(amizade.getSolicitante().getApelido())
        .imagemPerfil(amizade.getSolicitante().getImagemPerfil())
        .build();

    var destinatarioDto = UsuarioResponseDTO.builder()
        .id(amizade.getDestinatario().getId())
        .nomeCompleto(amizade.getDestinatario().getNomeCompleto())
        .apelido(amizade.getDestinatario().getApelido())
        .imagemPerfil(amizade.getDestinatario().getImagemPerfil())
        .build();

    var dto = AmizadeResponseDTO.builder()
        .id(amizade.getId())
        .status(amizade.getStatus())
        .dataSolicitacao(amizade.getDataSolicitacao())
        .solicitante(solicitanteDto)
        .destinatario(destinatarioDto)
        .build();

    return dto;
  }
}
