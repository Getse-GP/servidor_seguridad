package edu.sistema.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sistema.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{

	Optional<Usuario> findByUsername(String username);
}
