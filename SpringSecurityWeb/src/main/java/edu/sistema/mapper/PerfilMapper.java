package edu.sistema.mapper;

import edu.sistema.dto.PerfilDto;
import edu.sistema.entity.Perfil;

public class PerfilMapper {
	
    public static PerfilDto mapToPerfilDTO(Perfil perfil) {
        if (perfil == null) {
            return null;
        }
        return new PerfilDto(
            perfil.getId(),
            perfil.getPerfil()
        );
    }

    /**
     * Convierte un DTO de Perfil a una entidad Perfil.
     */
    public static Perfil mapToPerfil(PerfilDto perfilDTO) {
        if (perfilDTO == null) {
            return null;
        }
        return new Perfil(
            perfilDTO.getId(),
            perfilDTO.getPerfil()
        );
    }
}
