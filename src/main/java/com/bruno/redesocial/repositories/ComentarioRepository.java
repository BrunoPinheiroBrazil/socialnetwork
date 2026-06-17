package com.bruno.redesocial.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bruno.redesocial.models.Comentario;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
}
