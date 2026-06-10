package com.alexandria.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade que representa um livro do acervo.
 *
 * Espelha os campos do antigo {@code Book.java} (app Swing), agora
 * persistidos no MySQL via JPA/Hibernate.
 */
@Entity
@Table(name = "livro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    private String autor;

    private int anoLancamento;

    @Column(columnDefinition = "TEXT")
    private String sinopse;

    private int numeroPaginas;

    private int quantidadeDisponivel;

    /**
     * Comentarios associados ao livro (relacao 1:N).
     */
    @OneToMany(
            mappedBy = "livro",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonIgnoreProperties("livro")
    private List<Comentario> comentarios = new ArrayList<>();
}
