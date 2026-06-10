package com.alexandria.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.alexandria.biblioteca.model.Livro;
import com.alexandria.biblioteca.repository.LivroRepository;

/**
 * Regras de negocio do CRUD de livros.
 *
 * Equivale a logica que antes vivia em {@code Library.java} (app Swing),
 * agora delegando a persistencia ao {@link LivroRepository}.
 */
@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    /**
     * Pesquisa livros pelo titulo (parcial, ignorando maiusculas).
     * Se a busca vier vazia, devolve todos.
     */
    public List<Livro> pesquisar(String q) {
        if (q == null || q.isBlank()) {
            return listarTodos();
        }
        return livroRepository.findByTituloContainingIgnoreCase(q.trim());
    }

    public Optional<Livro> buscarPorId(Long id) {
        return livroRepository.findById(id);
    }

    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    /**
     * Atualiza os campos de um livro existente. Retorna {@code null}
     * se nao existir livro com o id informado.
     */
    public Livro atualizar(Long id, Livro dados) {
        return livroRepository.findById(id)
                .map(livro -> {
                    livro.setTitulo(dados.getTitulo());
                    livro.setAutor(dados.getAutor());
                    livro.setAnoLancamento(dados.getAnoLancamento());
                    livro.setSinopse(dados.getSinopse());
                    livro.setNumeroPaginas(dados.getNumeroPaginas());
                    livro.setQuantidadeDisponivel(dados.getQuantidadeDisponivel());
                    return livroRepository.save(livro);
                })
                .orElse(null);
    }

    public boolean deletar(Long id) {
        if (livroRepository.existsById(id)) {
            livroRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
