package com.projeto.cadastrousuario.infrastructure.repository;

import com.projeto.cadastrousuario.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    @Transactional //caso dar erro, não deletar email
    void deleteByEmail(String email);
}
