package com.alexandria.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexandria.biblioteca.model.Comentario;

/**
 * Acesso aos dados de {@link Comentario}.
 */
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    /**
     * Lista todos os comentarios de um determinado livro.
     */
    List<Comentario> findByLivroId(Long livroId);
}
