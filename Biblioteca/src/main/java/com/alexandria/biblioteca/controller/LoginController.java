package com.alexandria.biblioteca.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

/**
 * Login simples (trabalho de escola).
 *
 * Os usuarios ficam guardados em memoria (um Map). Isso e uma "ma pratica"
 * proposital: nada de banco nem Spring Security, e os dados somem quando o
 * servidor reinicia. Ja vem com o usuario admin/1234.
 */
@Controller
public class LoginController {

    // usuario -> senha (em memoria)
    private static final Map<String, String> USUARIOS = new HashMap<>();

    static {
        USUARIOS.put("admin", "1234");
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String fazerLogin(
            @RequestParam String usuario,
            @RequestParam String senha,
            HttpSession session
    ) {
        if (senha.equals(USUARIOS.get(usuario))) {
            session.setAttribute("logado", true);
            return "redirect:/livros";
        }
        return "redirect:/login?erro";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    // ---- Criar conta ----

    @GetMapping("/criar-conta")
    public String mostrarCriarConta() {
        return "criar-conta";
    }

    @PostMapping("/criar-conta")
    public String criarConta(
            @RequestParam String usuario,
            @RequestParam String senha
    ) {
        if (usuario.isBlank() || senha.isBlank() || USUARIOS.containsKey(usuario)) {
            return "redirect:/criar-conta?erro";
        }
        USUARIOS.put(usuario, senha);
        return "redirect:/login?criada";
    }

    // ---- Restaurar senha ----

    @GetMapping("/restaurar-senha")
    public String mostrarRestaurar() {
        return "restaurar-senha";
    }

    @PostMapping("/restaurar-senha")
    public String restaurarSenha(
            @RequestParam String usuario,
            @RequestParam String novaSenha
    ) {
        if (!USUARIOS.containsKey(usuario) || novaSenha.isBlank()) {
            return "redirect:/restaurar-senha?erro";
        }
        USUARIOS.put(usuario, novaSenha);
        return "redirect:/login?restaurada";
    }
}
