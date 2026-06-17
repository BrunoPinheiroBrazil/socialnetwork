package com.bruno.redesocial.services;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bruno.redesocial.models.Amizade;
import com.bruno.redesocial.models.StatusAmizade;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.repositories.AmizadeRepository;
import com.bruno.redesocial.repositories.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
public class AmizadeServiceTest {

  @InjectMocks
  private AmizadeService amizadeService;
  @Mock
  private UsuarioRepository usuarioRepository;
  @Mock
  private AmizadeRepository amizadeRepository;

  @Test
  public void naoDevePermitirEnviarConviteParaSiMesmo() {
    // Arrange
    String emailUsuario = "usuario@email.com";

    Usuario user = new Usuario();
    user.setId(1L);
    user.setEmail(emailUsuario);

    when(usuarioRepository.findByEmail(emailUsuario)).thenReturn(Optional.of(user));

    // Act & Assert
    assertThrows(Exception.class, () -> {
      amizadeService.enviarConvite(emailUsuario, 1L);
    });
  }

  @Test
  public void naoDevePermitirEnviarConviteSeJaHouverAmizade() {
    //Arrange
    String emailUsuario1 = "usuario1@email.com";

    Usuario user1 = new Usuario();
    user1.setId(1L);
    user1.setEmail(emailUsuario1);

    String emailUsuario2 = "usuario2@email.com";

    Usuario user2 = new Usuario();
    user2.setId(2L);
    user2.setEmail(emailUsuario2);

    Amizade amizadeExistente = new Amizade();

    amizadeExistente.setStatus(StatusAmizade.ACEITO);

    when(usuarioRepository.findByEmail(emailUsuario1)).thenReturn(Optional.of(user1));
    when(usuarioRepository.findById(2L)).thenReturn(Optional.of(user2));

    when(amizadeRepository.findByUsuarios(user1, user2)).thenReturn(Optional.of(amizadeExistente));

    //Act & Assert
    assertThrows(Exception.class, () -> {
      amizadeService.enviarConvite(emailUsuario1, 2L);
    });
  }
}
