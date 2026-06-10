package com.alexandria.biblioteca;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.alexandria.biblioteca.model.Comentario;
import com.alexandria.biblioteca.model.Livro;
import com.alexandria.biblioteca.repository.ComentarioRepository;
import com.alexandria.biblioteca.repository.LivroRepository;

/**
 * Exercita a camada de persistencia de ponta a ponta (Hibernate cria o
 * schema, os repositorios gravam e leem) usando um banco H2 em memoria.
 *
 * Prova que entidades, relacao 1:N e repositorios estao corretos, sem
 * depender de um MySQL instalado.
 */
@DataJpaTest
class PersistenciaTest {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Test
    void salvaLivroComComentarioEConsultaRelacao() {
        // 1. cria e salva um livro
        Livro livro = new Livro();
        livro.setTitulo("Dom Casmurro");
        livro.setAutor("Machado de Assis");
        livro.setAnoLancamento(1899);
        livro.setSinopse("Bentinho e o ciume por Capitu.");
        livro.setNumeroPaginas(256);
        livro.setQuantidadeDisponivel(5);
        Livro salvo = livroRepository.save(livro);

        assertThat(salvo.getId()).isNotNull();

        // 2. adiciona um comentario ligado a esse livro (relacao 1:N)
        Comentario c = new Comentario();
        c.setTexto("Leitura excelente.");
        c.setAutor("Maria");
        c.setLivro(salvo);
        comentarioRepository.save(c);

        // 3. consulta pelo metodo derivado findByLivroId
        List<Comentario> comentarios =
                comentarioRepository.findByLivroId(salvo.getId());

        assertThat(comentarios).hasSize(1);
        assertThat(comentarios.get(0).getAutor()).isEqualTo("Maria");
        assertThat(comentarios.get(0).getLivro().getId())
                .isEqualTo(salvo.getId());

        // 4. confirma a leitura do livro
        assertThat(livroRepository.findAll()).hasSize(1);
    }
}
