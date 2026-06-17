package com.bruno.redesocial.services;

import com.bruno.redesocial.dtos.UsuarioRequestDTO;
import com.bruno.redesocial.dtos.UsuarioResponseDTO;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.repositories.UsuarioRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
  @Autowired
  private UsuarioRepository usuarioRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto) {
    // 1. Regra de Negócio: E-mail único
    if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
      throw new RuntimeException("Este e-mail já está registado na rede!");
    }

    // 2. Mapeamento Request -> Entidade
    var usuario = new Usuario();
    usuario.setNomeCompleto(dto.getNomeCompleto());
    usuario.setEmail(dto.getEmail());
    usuario.setApelido(dto.getApelido());
    usuario.setDataNascimento(dto.getDataNascimento());
    usuario.setImagemPerfil(dto.getImagemPerfil());

    // Magia da encriptação (BCrypt)
    usuario.setSenha(passwordEncoder.encode(dto.getSenha()));

    // 3. Salvar na Base de Dados via Hibernate
    var usuarioSalvo = usuarioRepository.save(usuario);

    // 4. Mapeamento Entidade -> Response (Deixamos a senha de fora!)
    var response = new UsuarioResponseDTO();
    response.setId(usuarioSalvo.getId());
    response.setNomeCompleto(usuarioSalvo.getNomeCompleto());
    response.setEmail(usuarioSalvo.getEmail());
    response.setApelido(usuarioSalvo.getApelido());
    response.setDataNascimento(usuarioSalvo.getDataNascimento());
    response.setImagemPerfil(usuarioSalvo.getImagemPerfil());
    response.setDataCadastro(usuarioSalvo.getDataCadastro());

    return response;
  }

  public List<UsuarioResponseDTO> pesquisarUsuarios(String termo) {
    var usuarios = usuarioRepository.pesquisarPorNomeOuApelido(termo);

    return usuarios.stream().map(usuario -> {
      var dto = new UsuarioResponseDTO();
      dto.setId(usuario.getId());
      dto.setNomeCompleto(usuario.getNomeCompleto());
      dto.setApelido(usuario.getApelido());
      dto.setImagemPerfil(usuario.getImagemPerfil());
      return dto;
    }).toList();
  }
}
