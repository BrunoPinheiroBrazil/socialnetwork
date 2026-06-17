package com.bruno.redesocial.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bruno.redesocial.models.Postagem;
import com.bruno.redesocial.models.Usuario;

@Repository
public interface PostagemRepository extends JpaRepository<Postagem, Long> {
  
  @Query("SELECT p FROM Postagem p WHERE p.visibilidade = 'PUBLICO' OR p.autor = :usuario OR " +
         "EXISTS (SELECT 1 FROM Amizade a WHERE a.status = 'ACEITO' AND " +
         "((a.solicitante = p.autor AND a.destinatario = :usuario) OR " +
         "(a.destinatario = p.autor AND a.solicitante = :usuario))) " +
         "ORDER BY p.dataCriacao DESC")
         List<Postagem> findFeedParaUsuario(@Param("usuario") Usuario usuario);
}
