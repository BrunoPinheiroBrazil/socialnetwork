package com.bruno.redesocial.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bruno.redesocial.models.Curtida;
import com.bruno.redesocial.models.Postagem;
import com.bruno.redesocial.models.Usuario;

public interface CurtidaRepository extends JpaRepository<Curtida, Long> {
  Optional<Curtida> findByUsuarioAndPostagem(Usuario usuario, Postagem postagem);
}
