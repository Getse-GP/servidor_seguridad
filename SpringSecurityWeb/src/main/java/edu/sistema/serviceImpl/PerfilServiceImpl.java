package edu.sistema.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import edu.sistema.dto.PerfilDto;
import edu.sistema.entity.Perfil;
import edu.sistema.mapper.PerfilMapper;
import edu.sistema.repository.PerfilRepository;
import edu.sistema.service.PerfilService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PerfilServiceImpl implements PerfilService{


    private final PerfilRepository perfilRepository;

    @Override
    public PerfilDto guardarPerfil(PerfilDto perfilDto) {

        // DTO  Entidad
        Perfil perfil = PerfilMapper.mapToPerfil(perfilDto);

        // Guardar
        Perfil savedPerfil = perfilRepository.save(perfil);

        // Entidad  DTO (usando el nombre correcto del metodo)
        return PerfilMapper.mapToPerfilDTO(savedPerfil);
    }

    @Override
    public PerfilDto obtenerPerfilPorId(Integer id) {
        Perfil perfil = perfilRepository.findById(id).orElse(null);
        if (perfil == null) return null;

        return PerfilMapper.mapToPerfilDTO(perfil);
    }

    @Override
    public List<PerfilDto> listarPerfiles() {
        return perfilRepository.findAll()
                .stream()
                .map(PerfilMapper::mapToPerfilDTO) // Método correcto
                .collect(Collectors.toList());
    }

    @Override
    public PerfilDto actualizarPerfil(Integer id, PerfilDto perfilDto) {

        Perfil perfil = perfilRepository.findById(id).orElse(null);
        if (perfil == null) return null;

        // Actualizar campos
        perfil.setPerfil(perfilDto.getPerfil());

        // Guardar cambios
        Perfil updated = perfilRepository.save(perfil);

        return PerfilMapper.mapToPerfilDTO(updated); // Metodo correcto
    }

    @Override
    public void eliminarPerfil(Integer id) {
        perfilRepository.deleteById(id);
    }
}
