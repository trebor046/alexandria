package com.alexandria.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alexandria.biblioteca.model.Comentario;
import com.alexandria.biblioteca.repository.ComentarioRepository;

/**
 * Regras de negocio do CRUD de comentarios.
 */
@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;

    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }

    public List<Comentario> listarPorLivro(Long livroId) {
        return comentarioRepository.findByLivroId(livroId);
    }

    public Comentario salvar(Comentario comentario) {
        return comentarioRepository.save(comentario);
    }

    /**
     * Atualiza texto/autor de um comentario existente. Retorna {@code null}
     * se nao existir comentario com o id informado.
     */
    public Comentario atualizar(Long id, Comentario dados) {
        return comentarioRepository.findById(id)
                .map(comentario -> {
                    comentario.setTexto(dados.getTexto());
                    comentario.setAutor(dados.getAutor());
                    return comentarioRepository.save(comentario);
                })
                .orElse(null);
    }

    public boolean deletar(Long id) {
        if (comentarioRepository.existsById(id)) {
            comentarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
