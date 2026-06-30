package com.biblioteca.usuarios.service;

import com.biblioteca.usuarios.dto.UsuarioDTO;
import com.biblioteca.usuarios.model.Usuario;
import com.biblioteca.usuarios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UsuarioDTO guardarUsuario(UsuarioDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setRol(dto.getRol());

        usuario.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );

        Usuario guardado = usuarioRepository.save(usuario);

        return convertirADto(guardado);
    }

    @Override
    public List<UsuarioDTO> obtenerTodos() {

        return usuarioRepository.findAll()
                .stream()
                .map(this::convertirADto)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO obtenerPorId(Long id) {

        Usuario usuario = usuarioRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado con ID: " + id
                        )
                );

        return convertirADto(usuario);
    }

    @Override
    public UsuarioDTO actualizar(Long id, UsuarioDTO dto) {

        Usuario existente = usuarioRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado con ID: " + id
                        )
                );

        existente.setNombre(dto.getNombre());
        existente.setEmail(dto.getEmail());
        existente.setRol(dto.getRol());

        if(dto.getPassword() != null &&
                !dto.getPassword().isEmpty()) {

            existente.setPassword(
                    passwordEncoder.encode(
                            dto.getPassword()
                    )
            );
        }

        Usuario actualizado =
                usuarioRepository.save(existente);

        return convertirADto(actualizado);
    }

    @Override
    public void eliminar(Long id) {

        Usuario usuario = usuarioRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado con ID: " + id
                        )
                );

        usuarioRepository.delete(usuario);
    }

    private UsuarioDTO convertirADto(Usuario entidad) {

        UsuarioDTO dto = new UsuarioDTO();

        dto.setId(entidad.getId());
        dto.setNombre(entidad.getNombre());
        dto.setEmail(entidad.getEmail());

        // nunca devolver password
        dto.setPassword(null);

        dto.setRol(entidad.getRol());

        return dto;
    }
}