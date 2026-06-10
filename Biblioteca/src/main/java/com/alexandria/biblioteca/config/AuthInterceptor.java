package com.alexandria.biblioteca.config;

import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Interceptor bem simples: se a sessao nao tem "logado=true",
 * manda o usuario de volta para a tela de login.
 */
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        HttpSession session = request.getSession(false);
        boolean logado = session != null && Boolean.TRUE.equals(session.getAttribute("logado"));

        if (!logado) {
            response.sendRedirect("/login");
            return false;
        }
        return true;
    }
}
