package com.bruno.redesocial.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.bruno.redesocial.dtos.ComentarioRequestDTO;
import com.bruno.redesocial.dtos.ComentarioResponseDTO;
import com.bruno.redesocial.dtos.UsuarioResponseDTO;
import com.bruno.redesocial.models.Comentario;
import com.bruno.redesocial.models.Curtida;
import com.bruno.redesocial.models.Postagem;
import com.bruno.redesocial.models.StatusAmizade;
import com.bruno.redesocial.models.Usuario;
import com.bruno.redesocial.models.VisibilidadePostagem;
import com.bruno.redesocial.repositories.AmizadeRepository;
import com.bruno.redesocial.repositories.ComentarioRepository;
import com.bruno.redesocial.repositories.CurtidaRepository;
import com.bruno.redesocial.repositories.PostagemRepository;
import com.bruno.redesocial.repositories.UsuarioRepository;

@Service
public class InteracaoService {
  @Autowired
  private UsuarioRepository usuarioRepository;
  @Autowired
  private PostagemRepository postagemRepository;
  @Autowired
  private ComentarioRepository comentarioRepository;
  @Autowired
  private CurtidaRepository curtidaRepository;
  @Autowired
  private AmizadeRepository amizadeRepository;

  private void validarPermissao(Usuario usuario, Postagem postagem) {
    if (postagem.getVisibilidade() == VisibilidadePostagem.PUBLICO)
      return;
    if (postagem.getAutor().getId().equals(usuario.getId()))
      return;

    var amizade = amizadeRepository.findByUsuarios(usuario, postagem.getAutor());

    if (amizade.isEmpty() || amizade.get().getStatus() != StatusAmizade.ACEITO) {
      throw new ResponseStatusException(HttpStatus.FORBIDDEN,
          "Acesso negado: Você não tem permissão para interagir com esta postagem.");
    }
  }

  public void curtirPostagem(Long postagemId, String emailUsuario) {
    var usuario = usuarioRepository.findByEmail(emailUsuario).orElseThrow();
    var postagem = postagemRepository.findById(postagemId).orElseThrow();

    validarPermissao(usuario, postagem);

    var curtidaExistente = curtidaRepository.findByUsuarioAndPostagem(usuario, postagem);
    if (curtidaExistente.isPresent()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Spam detectado! Você já curtiu esta postagem.");
    }

    var curtida = new Curtida();

    curtida.setUsuario(usuario);
    curtida.setPostagem(postagem);
    curtidaRepository.save(curtida);
  }

  public ComentarioResponseDTO comentarPostagem(Long postagemId, String emailUsuario, ComentarioRequestDTO dto) {
    var usuario = usuarioRepository.findByEmail(emailUsuario).orElseThrow();
    var postagem = postagemRepository.findById(postagemId).orElseThrow();

    validarPermissao(usuario, postagem);

    var comentario = new Comentario();
    comentario.setTexto(dto.getTexto());
    comentario.setAutor(usuario);
    comentario.setPostagem(postagem);

    var comentarioSalvo = comentarioRepository.save(comentario);

    return mapearParaDTO(comentarioSalvo);
  }

  private ComentarioResponseDTO mapearParaDTO(Comentario comentario) {
    var comentarioAutor = comentario.getAutor();

    var autorDTO = UsuarioResponseDTO.builder()
        .id(comentarioAutor.getId())
        .nomeCompleto(comentarioAutor.getNomeCompleto())
        .apelido(comentarioAutor.getApelido())
        .imagemPerfil(comentarioAutor.getImagemPerfil())
        .build();

      var dto = ComentarioResponseDTO.builder()
        .id(comentario.getId())
        .texto(comentario.getTexto())
        .dataCriacao(comentario.getDataCriacao())
        .autor(autorDTO)
        .build();

    return dto;
  }
}
