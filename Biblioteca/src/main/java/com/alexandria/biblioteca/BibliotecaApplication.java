package com.alexandria.biblioteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicacao ALEXANDRIA - Biblioteca.
 *
 * Ao subir (porta 8080), o Hibernate conecta no MySQL e cria/atualiza as
 * tabelas (livro e comentario), e a aplicacao expoe a API REST (/api/livro,
 * /api/comentario) e as paginas Thymeleaf (/livros).
 */
@SpringBootApplication
public class BibliotecaApplication {

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
    }
}
