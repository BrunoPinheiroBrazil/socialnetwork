package com.bruno.redesocial.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.bruno.redesocial.models.Postagem;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.models.VisibilidadePostagem;
import com.bruno.redesocial.repositories.AmizadeRepository;
import com.bruno.redesocial.repositories.PostagemRepository;
import com.bruno.redesocial.repositories.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
public class InteracaoServiceTest {
  @InjectMocks
  private InteracaoService interacaoService;
  @Mock
  private AmizadeRepository amizadeRepository;
  @Mock 
  private UsuarioRepository usuarioRepository;
  @Mock
  private PostagemRepository postagemRepository;

  @Test
  public void deveBloquearInteracaoEmPostagemPrivadaDeNaoAmigos() {
    // Arrange
    Long postagemId = 1L;
    String emailInvasor = "hacker@email.com";

    var invasor = new Usuario();
    invasor.setId(99L);
    invasor.setEmail(emailInvasor);

    var autor = new Usuario();
    autor.setId(1L);

    var postagemPrivada = new Postagem();
    postagemPrivada.setId(postagemId);
    postagemPrivada.setAutor(autor);
    postagemPrivada.setVisibilidade(VisibilidadePostagem.PRIVADO);

    when(usuarioRepository.findByEmail(emailInvasor)).thenReturn(Optional.of(invasor));
    when(postagemRepository.findById(postagemId)).thenReturn(Optional.of(postagemPrivada));
    
    when(amizadeRepository.findByUsuarios(invasor, autor)).thenReturn(Optional.empty());

    // Act
    // Assert
    var excecao = assertThrows(ResponseStatusException.class, () -> {
      interacaoService.curtirPostagem(postagemId, emailInvasor);
    });
    assertEquals(HttpStatus.FORBIDDEN, excecao.getStatusCode());
  }
}
