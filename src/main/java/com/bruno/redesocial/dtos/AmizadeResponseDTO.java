package com.bruno.redesocial.dtos;
import java.time.LocalDateTime;
import com.bruno.redesocial.models.StatusAmizade;

import lombok.Data;

@Data
public class AmizadeResponseDTO {
  private Long id;
  private UsuarioResponseDTO solicitante;
  private UsuarioResponseDTO destinatario;
  private StatusAmizade status;
  private LocalDateTime dataSolicitacao;
}
