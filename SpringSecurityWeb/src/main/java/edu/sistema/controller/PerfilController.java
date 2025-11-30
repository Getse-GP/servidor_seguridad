package edu.sistema.controller;

import java.util.List;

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

import edu.sistema.dto.PerfilDto;
import edu.sistema.service.PerfilService;
import lombok.AllArgsConstructor;

@CrossOrigin("*")

@AllArgsConstructor
@RestController
@RequestMapping("/api/perfil")
public class PerfilController {

	  private final PerfilService perfilService;

	    @PostMapping
	    public ResponseEntity<PerfilDto> crearPerfil(@RequestBody PerfilDto perfilDto) {
	        PerfilDto nuevoPerfil = perfilService.guardarPerfil(perfilDto);
	        return ResponseEntity.ok(nuevoPerfil);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<PerfilDto> obtenerPerfil(@PathVariable Integer id) {
	        PerfilDto perfil = perfilService.obtenerPerfilPorId(id);
	        if (perfil == null) {
	            return ResponseEntity.notFound().build();
	        }
	        return ResponseEntity.ok(perfil);
	    }

	    @GetMapping
	    public ResponseEntity<List<PerfilDto>> listarPerfiles() {
	        return ResponseEntity.ok(perfilService.listarPerfiles());
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<PerfilDto> actualizarPerfil(
	            @PathVariable Integer id,
	            @RequestBody PerfilDto perfilDto) {

	        PerfilDto actualizado = perfilService.actualizarPerfil(id, perfilDto);

	        if (actualizado == null) {
	            return ResponseEntity.notFound().build();
	        }

	        return ResponseEntity.ok(actualizado);
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> eliminarPerfil(@PathVariable Integer id) {
	        perfilService.eliminarPerfil(id);
	        return ResponseEntity.noContent().build();
	    }
}
