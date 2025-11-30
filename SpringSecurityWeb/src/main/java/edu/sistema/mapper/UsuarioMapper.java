package edu.sistema.mapper;

import edu.sistema.dto.UsuarioDto;
import edu.sistema.entity.Perfil;
import edu.sistema.entity.Usuario;

public class UsuarioMapper {
	
      //Convierte una entidad Usuario a un DTO de Usuario.
     
    public static UsuarioDto mapToUsuarioDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioDto(
                usuario.getId(),
                usuario.getEstatus(),
                usuario.getFechaRegistro(),
                usuario.getUsername(),
                null, // password siempre se envía como null en respuestas
                PerfilMapper.mapToPerfilDTO(usuario.getPerfil())
            );
    }

    
     //Convierte un DTO de Usuario a una entidad Usuario.
    
    public static Usuario mapToUsuario(UsuarioDto usuarioDTO) {
        if (usuarioDTO == null) {
            return null;
        }

        // Mapeamos el DTO de Perfil a la entidad Perfil
        Perfil perfil = PerfilMapper.mapToPerfil(usuarioDTO.getPerfil());
        
        // Creamos la entidad Usuario. NOTA: La contraseña (password)
        // en la entidad resultante será nula o debe ser manejada
        // por la capa de servicio (por ejemplo, buscándola en la base de datos)
        return new Usuario(
            usuarioDTO.getId(),
            usuarioDTO.getEstatus(),
            usuarioDTO.getFechaRegistro(),
            null, // Se deja como null ya que no está en el DTO
            usuarioDTO.getUsername(),
            perfil
        );
    }
}
