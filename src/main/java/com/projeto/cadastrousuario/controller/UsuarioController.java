package com.projeto.cadastrousuario.controller;

import com.projeto.cadastrousuario.business.UsuarioService;
import com.projeto.cadastrousuario.infrastructure.entitys.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Usuários", description = "Criar, buscar, atualizar e excluir usuários")
@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Operation(summary = "Cadastra um usuário", description = "O e-mail precisa ser único; um e-mail repetido devolve 409.")
    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Busca um usuário pelo e-mail", description = "Devolve 404 se o e-mail não existir.")
    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @Operation(summary = "Exclui um usuário pelo e-mail")
    @DeleteMapping
    public ResponseEntity<Void> deletarUsuario(@RequestParam String email){
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Atualiza um usuário pelo id", description = "Só os campos enviados mudam; devolve 404 se o id não existir.")
    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorId(@RequestParam Integer id, @RequestBody Usuario usuario){
        usuarioService.atualizarUsuarioPorId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
