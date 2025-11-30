package edu.sistema.serviceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import edu.sistema.dto.UsuarioDto;
import edu.sistema.entity.Usuario;
import edu.sistema.mapper.UsuarioMapper;
import edu.sistema.repository.UsuarioRepository;
import edu.sistema.service.UsuarioService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{


    private final UsuarioRepository usuarioRepository;

    @Override
    public UsuarioDto guardarUsuario(UsuarioDto usuarioDto) {
        Usuario usuario = UsuarioMapper.mapToUsuario(usuarioDto);

        // Guardar contrasena tal cual viene en el DTO
        if (usuarioDto.getPassword() != null) {
            usuario.setPassword(usuarioDto.getPassword());
        }

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return UsuarioMapper.mapToUsuarioDTO(usuarioGuardado);
    }

    @Override
    public UsuarioDto obtenerUsuarioPorId(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        return UsuarioMapper.mapToUsuarioDTO(usuario);
    }

    @Override
    public UsuarioDto obtenerPorUsername(String username) {
        Optional<Usuario> optUsuario = usuarioRepository.findByUsername(username);
        return optUsuario.map(UsuarioMapper::mapToUsuarioDTO).orElse(null);
    }

    @Override
    public List<UsuarioDto> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioMapper::mapToUsuarioDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDto actualizarUsuario(Integer id, UsuarioDto usuarioDto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        usuario.setEstatus(usuarioDto.getEstatus());
        usuario.setFechaRegistro(usuarioDto.getFechaRegistro());
        usuario.setUsername(usuarioDto.getUsername());
        usuario.setPerfil(UsuarioMapper.mapToUsuario(usuarioDto).getPerfil());

        if (usuarioDto.getPassword() != null) {
            usuario.setPassword(usuarioDto.getPassword()); // texto plano
        }

        Usuario actualizado = usuarioRepository.save(usuario);
        return UsuarioMapper.mapToUsuarioDTO(actualizado);
    }

    @Override
    public void eliminarUsuario(Integer id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("No existe usuario con ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }
    @Override
    public boolean validarPassword(String plainPassword, String hashedPassword) {
        return plainPassword.trim().equals(hashedPassword.trim());
    }
    
    @Override
    public Usuario obtenerUsuarioEntidadPorUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElse(null);
    }

}
