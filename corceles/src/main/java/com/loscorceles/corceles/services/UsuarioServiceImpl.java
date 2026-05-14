package com.loscorceles.corceles.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.loscorceles.corceles.dtos.UsuarioDTO;
import com.loscorceles.corceles.mapper.UsuarioMapper;
import com.loscorceles.corceles.models.Usuario;
import com.loscorceles.corceles.repositories.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioDTO crear(UsuarioDTO dto) {
        if (usuarioRepository.existsByNombre(dto.getNombredto())) {
            throw new RuntimeException("El nombre ya esta registrado");
        }
        Usuario usuario = usuarioMapper.toUsuario(dto);
        usuario.setContrasena(passwordEncoder.encode(dto.getPassword()));
        return usuarioMapper.toUsuarioDto(usuarioRepository.save(usuario));
    }

    @Override
    public UsuarioDTO actualizar(String id, UsuarioDTO dto) {
        Usuario usuario = buscarPorId(id);
        usuario.setNombre(dto.getNombredto());
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            usuario.setContrasena(passwordEncoder.encode(dto.getPassword()));
        }
        if (dto.getRoles() != null) {
            usuario.setRoles(dto.getRoles());
        }
        return usuarioMapper.toUsuarioDto(usuarioRepository.save(usuario));
    }

    @Override
    public void eliminar(String id) {
        buscarPorId(id);
        usuarioRepository.deleteById(id);
    }

    private Usuario buscarPorId(String id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado por id"));
    }
}
