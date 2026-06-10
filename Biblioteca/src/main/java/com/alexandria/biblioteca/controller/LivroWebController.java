package com.alexandria.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.alexandria.biblioteca.model.Livro;
import com.alexandria.biblioteca.service.LivroService;

/**
 * Controller MVC (Thymeleaf) das paginas de livros.
 *
 * Espelha as telas do antigo app Swing:
 *   - lista de livros  (BookListWindow)
 *   - cadastro/edicao  (BookRegisterWindow)
 */
@Controller
public class LivroWebController {

    private final LivroService livroService;

    public LivroWebController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping("/")
    public String raiz() {
        return "redirect:/livros";
    }

    @GetMapping("/livros")
    public String listar(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("livros", livroService.pesquisar(q));
        model.addAttribute("q", q);
        return "lista";
    }

    @GetMapping("/livros/novo")
    public String novo(Model model) {
        model.addAttribute("livro", new Livro());
        model.addAttribute("livros", livroService.listarTodos());
        return "form";
    }

    @GetMapping("/livros/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Livro livro = livroService.buscarPorId(id).orElse(null);
        if (livro == null) {
            return "redirect:/livros";
        }
        model.addAttribute("livro", livro);
        model.addAttribute("livros", livroService.listarTodos());
        return "form";
    }

    @PostMapping("/livros/salvar")
    public String salvar(@ModelAttribute Livro livro) {
        if (livro.getId() != null) {
            livroService.atualizar(livro.getId(), livro);
        } else {
            livroService.salvar(livro);
        }
        return "redirect:/livros";
    }

    @GetMapping("/livros/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        livroService.deletar(id);
        return "redirect:/livros";
    }
}
