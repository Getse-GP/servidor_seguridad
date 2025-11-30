package edu.sistema.service;

import java.util.List;

import edu.sistema.dto.UsuarioDto;
import edu.sistema.entity.Usuario;

public interface UsuarioService {

	 UsuarioDto guardarUsuario(UsuarioDto usuarioDto);

	    UsuarioDto obtenerUsuarioPorId(Integer id);

	    UsuarioDto obtenerPorUsername(String username);

	    List<UsuarioDto> listarUsuarios();

	    UsuarioDto actualizarUsuario(Integer id, UsuarioDto usuarioDto);

	    void eliminarUsuario(Integer id);
	    
	    boolean validarPassword(String plainPassword, String hashedPassword);

	    Usuario obtenerUsuarioEntidadPorUsername(String username);

}
