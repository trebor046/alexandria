package com.alexandria.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexandria.biblioteca.model.Livro;

/**
 * Acesso aos dados de {@link Livro}.
 *
 * Herda do {@code JpaRepository} as operacoes de CRUD
 * (save, findAll, findById, deleteById, ...).
 */
public interface LivroRepository extends JpaRepository<Livro, Long> {

    /**
     * Busca livros cujo titulo contenha o trecho informado
     * (ignorando maiusculas/minusculas).
     */
    java.util.List<Livro> findByTituloContainingIgnoreCase(String titulo);
}
