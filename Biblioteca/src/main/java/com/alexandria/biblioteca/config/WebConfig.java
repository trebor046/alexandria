package com.alexandria.biblioteca.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Registra o interceptor de login.
 *
 * Protege as paginas de livros (/livros e /livros/**) e libera o login,
 * o logout e os arquivos estaticos. A API REST (/api/**) fica de fora,
 * para o Web-client continuar funcionando sem precisar logar.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor())
                .addPathPatterns("/livros", "/livros/**")
                .excludePathPatterns("/login", "/logout", "/criar-conta", "/restaurar-senha", "/css/**", "/js/**");
    }
}
