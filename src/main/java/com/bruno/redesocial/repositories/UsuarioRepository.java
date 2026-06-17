package com.bruno.redesocial.repositories;

import com.bruno.redesocial.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  Optional<Usuario> findByEmail(String email);

  @Query("SELECT u FROM Usuario u WHERE LOWER(u.nomeCompleto) " +
      "LIKE LOWER(CONCAT('%', :termo, '%')) OR LOWER(u.apelido) LIKE LOWER(CONCAT('%', :termo, '%'))")
  List<Usuario> pesquisarPorNomeOuApelido(@Param("termo") String termo);
}
