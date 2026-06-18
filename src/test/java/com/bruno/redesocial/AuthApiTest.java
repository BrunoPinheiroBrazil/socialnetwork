package com.bruno.redesocial;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.repositories.UsuarioRepository;
import com.bruno.redesocial.security.TokenService;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class AuthApiTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private UsuarioRepository usuarioRepository;

  @MockitoBean
  private TokenService tokenService;

  @MockitoBean
  private PasswordEncoder passwordEncoder;

  @Test
  void deveRetornar401QuandoCredenciaisInvalidas() throws Exception {
    mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"email\":\"naoexiste@teste.com\", \"senha\":\"123456\"}"))
        .andExpect(status().isUnauthorized());
  }

  @Test
  void deveRetornar200QuandoLoginSucesso() throws Exception {
    var usuario = new Usuario();
    usuario.setEmail("teste@teste.com");
    usuario.setSenha("encodedPassword");

    when(usuarioRepository.findByEmail("teste@teste.com")).thenReturn(Optional.of(usuario));
    when(passwordEncoder.matches("123456", "encodedPassword")).thenReturn(true);
    when(tokenService.gerarToken(usuario)).thenReturn("token-de-teste");

    mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{\"email\":\"teste@teste.com\", \"senha\":\"123456\"}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.token").value("token-de-teste"));
  }
}