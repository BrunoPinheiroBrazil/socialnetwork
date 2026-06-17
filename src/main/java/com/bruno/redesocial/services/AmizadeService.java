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
    var dto = new AmizadeResponseDTO();
    dto.setId(amizade.getId());
    dto.setStatus(amizade.getStatus());
    dto.setDataSolicitacao(amizade.getDataSolicitacao());

    var solicitanteDto = new UsuarioResponseDTO();
    solicitanteDto.setId(amizade.getSolicitante().getId());
    solicitanteDto.setNomeCompleto(amizade.getSolicitante().getNomeCompleto());
    solicitanteDto.setApelido(amizade.getSolicitante().getApelido());
    solicitanteDto.setImagemPerfil(amizade.getSolicitante().getImagemPerfil());
    dto.setSolicitante(solicitanteDto);

    var destinatarioDto = new UsuarioResponseDTO();
    destinatarioDto.setId(amizade.getDestinatario().getId());
    destinatarioDto.setNomeCompleto(amizade.getDestinatario().getNomeCompleto());
    destinatarioDto.setApelido(amizade.getDestinatario().getApelido());
    destinatarioDto.setImagemPerfil(amizade.getDestinatario().getImagemPerfil());
    dto.setDestinatario(destinatarioDto);

    return dto;
  }
}
