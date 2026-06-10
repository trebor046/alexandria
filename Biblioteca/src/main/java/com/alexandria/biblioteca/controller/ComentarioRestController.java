package com.alexandria.biblioteca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alexandria.biblioteca.model.Comentario;
import com.alexandria.biblioteca.model.Livro;
import com.alexandria.biblioteca.service.ComentarioService;
import com.alexandria.biblioteca.service.LivroService;

/**
 * API REST de comentarios.
 *
 * Endpoints (conforme o documento ALEXANDRIA):
 *   GET    /api/comentario/livro/{id}  lista comentarios de um livro
 *   POST   /api/comentario             cria  (body precisa de livro.id)
 *   PUT    /api/comentario/{id}        atualiza
 *   DELETE /api/comentario/{id}        remove
 */
@RestController
@RequestMapping("/api/comentario")
@CrossOrigin(origins = "*")
public class ComentarioRestController {

    private final ComentarioService comentarioService;
    private final LivroService livroService;

    public ComentarioRestController(ComentarioService comentarioService, LivroService livroService) {
        this.comentarioService = comentarioService;
        this.livroService = livroService;
    }

    @GetMapping("/livro/{livroId}")
    public List<Comentario> listarPorLivro(@PathVariable Long livroId) {
        return comentarioService.listarPorLivro(livroId);
    }

    @PostMapping
    public ResponseEntity<Comentario> criar(@RequestBody Comentario comentario) {
        // O corpo deve trazer o livro ao qual o comentario pertence: {"livro":{"id":1}}
        if (comentario.getLivro() == null || comentario.getLivro().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        Livro livro = livroService.buscarPorId(comentario.getLivro().getId()).orElse(null);
        if (livro == null) {
            return ResponseEntity.notFound().build();
        }
        comentario.setLivro(livro);
        return ResponseEntity.ok(comentarioService.salvar(comentario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comentario> atualizar(@PathVariable Long id, @RequestBody Comentario comentario) {
        Comentario atualizado = comentarioService.atualizar(id, comentario);
        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (comentarioService.deletar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
