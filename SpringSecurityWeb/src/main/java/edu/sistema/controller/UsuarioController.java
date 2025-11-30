package edu.sistema.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.sistema.dto.LoginRequest;
import edu.sistema.dto.UsuarioDto;
import edu.sistema.entity.Usuario;
import edu.sistema.mapper.UsuarioMapper;
import edu.sistema.service.UsuarioService;
import lombok.AllArgsConstructor;

@CrossOrigin("*")

@AllArgsConstructor
@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {


    private final UsuarioService usuarioService;

    // Crear usuario
    @PostMapping
    public ResponseEntity<UsuarioDto> crearUsuario(@RequestBody UsuarioDto usuarioDto) {
        UsuarioDto creado = usuarioService.guardarUsuario(usuarioDto);
        return ResponseEntity.ok(creado);
    }
    
 // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

        Usuario usuario = usuarioService.obtenerUsuarioEntidadPorUsername(loginRequest.getUsername());

        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario no encontrado");
        }

        boolean passwordValido = usuarioService.validarPassword(
            loginRequest.getPassword(),
            usuario.getPassword()
        );

        if (!passwordValido) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Contraseña incorrecta");
        }

        // Retornar info sin password usando DTO
        UsuarioDto respuesta = UsuarioMapper.mapToUsuarioDTO(usuario);
        return ResponseEntity.ok(respuesta);
    }

    
    // Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> obtenerUsuario(@PathVariable Integer id) {
        UsuarioDto usuario = usuarioService.obtenerUsuarioPorId(id);
        return ResponseEntity.ok(usuario);
    }

    // Obtener usuario por username
    @GetMapping("/username/{username}")
    public ResponseEntity<UsuarioDto> obtenerPorUsername(@PathVariable String username) {
        UsuarioDto usuario = usuarioService.obtenerPorUsername(username);
        return ResponseEntity.ok(usuario);
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listarUsuarios() {
        List<UsuarioDto> lista = usuarioService.listarUsuarios();
        return ResponseEntity.ok(lista);
    }

    // Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDto> actualizarUsuario(
            @PathVariable Integer id,
            @RequestBody UsuarioDto usuarioDto) {

        UsuarioDto actualizado = usuarioService.actualizarUsuario(id, usuarioDto);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Integer id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
	
}
