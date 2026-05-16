package com.biblioteca.usuarios.service;

import com.biblioteca.usuarios.dto.UsuarioDTO;
import com.biblioteca.usuarios.model.Usuario;
import com.biblioteca.usuarios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Requisito obligatorio
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder; // Para el cifrado de credenciales

    @Override
    public UsuarioDTO guardarUsuario(UsuarioDTO dto) {
        // 1. Convertir DTO a Entidad (Mapeo manual para asegurar control)
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setRol(dto.getRol()); // Bibliotecario o Socio

        // 2. Cifrado obligatorio de contraseña con BCrypt [4, 5]
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        // 3. Persistencia en la base de datos independiente [6, 7]
        Usuario guardado = usuarioRepository.save(usuario);

        // 4. Retornar DTO (Nunca devolver la entidad directamente) [2, 3]
        return convertirADto(guardado);
    }

    @Override
    public List<UsuarioDTO> obtenerTodos() {
        return usuarioRepository.findAll().stream()
                .map(this::convertirADto)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO obtenerPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return convertirADto(usuario);
    }

    @Override
    public UsuarioDTO actualizar(Long id, UsuarioDTO dto) {
        Usuario existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        existente.setNombre(dto.getNombre());
        existente.setEmail(dto.getEmail());
        if(dto.getPassword() != null) {
            existente.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        return convertirADto(usuarioRepository.save(existente));
    }

    @Override
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    // Método auxiliar de mapeo (Requisito de usar DTOs) [2, 3]
    private UsuarioDTO convertirADto(Usuario entidad) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(entidad.getId());
        dto.setNombre(entidad.getNombre());
        dto.setEmail(entidad.getEmail());
        dto.setRol(entidad.getRol());
        return dto;
    }
}