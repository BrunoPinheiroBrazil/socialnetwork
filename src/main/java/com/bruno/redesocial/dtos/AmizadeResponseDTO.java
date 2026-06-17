package com.bruno.redesocial.dtos;
import java.time.LocalDateTime;
import com.bruno.redesocial.models.StatusAmizade;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AmizadeResponseDTO {
  private Long id;
  private UsuarioResponseDTO solicitante;
  private UsuarioResponseDTO destinatario;
  private StatusAmizade status;
  private LocalDateTime dataSolicitacao;
}
