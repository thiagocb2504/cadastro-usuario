package com.projeto.cadastrousuario.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI cadastroUsuarioOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Cadastro de Usuário")
                .version("1.0")
                .description("""
                        CRUD de usuários em Spring Boot, organizado em controller, service e repository.
                        O banco é H2 em memória: os dados de teste somem quando o servidor reinicia.""")
                .contact(new Contact().name("Thiago Brito").url("https://thiagobrito.is-a.dev")));
    }
}
