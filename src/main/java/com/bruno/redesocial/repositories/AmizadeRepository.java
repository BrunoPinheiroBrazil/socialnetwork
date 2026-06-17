package com.bruno.redesocial.repositories;

import com.bruno.redesocial.models.Amizade;
import com.bruno.redesocial.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AmizadeRepository extends JpaRepository<Amizade, Long> {
  @Query("SELECT a FROM Amizade a WHERE " +
         "(a.solicitante = :usuario1 AND a.destinatario = :usuario2) OR " +
         "(a.solicitante = :usuario2 AND a.destinatario = :usuario1)")
  Optional<Amizade> findByUsuarios(@Param("usuario1") Usuario usuario1, @Param("usuario2") Usuario usuario2);
}
