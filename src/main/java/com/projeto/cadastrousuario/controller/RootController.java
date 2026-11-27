package com.projeto.cadastrousuario.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** A raiz leva direto para a documentação interativa. */
@Hidden
@Controller
public class RootController {

    @GetMapping("/")
    public String raiz() {
        return "redirect:/swagger-ui/index.html";
    }
}
