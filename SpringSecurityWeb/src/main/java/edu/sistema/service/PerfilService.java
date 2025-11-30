package edu.sistema.service;

import java.util.List;

import edu.sistema.dto.PerfilDto;

public interface PerfilService {

	 PerfilDto guardarPerfil(PerfilDto perfilDto);

	    PerfilDto obtenerPerfilPorId(Integer id);

	    List<PerfilDto> listarPerfiles();

	    PerfilDto actualizarPerfil(Integer id, PerfilDto perfilDto);

	    void eliminarPerfil(Integer id);
}
