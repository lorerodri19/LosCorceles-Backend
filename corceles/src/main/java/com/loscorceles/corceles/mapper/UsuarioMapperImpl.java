package com.loscorceles.corceles.mapper;

import java.util.Set;

import org.springframework.stereotype.Component;

import com.loscorceles.corceles.dtos.UsuarioDTO;
import com.loscorceles.corceles.models.Roles;
import com.loscorceles.corceles.models.Usuario;

@Component
public class UsuarioMapperImpl implements UsuarioMapper {
    @Override
    public Usuario toUsuario(UsuarioDTO dto) {
        if (dto == null) return null;

        return Usuario.builder()
                .nombre(dto.getNombredto())
                .contrasena(dto.getPassword())
                .roles(dto.getRoles() != null ? dto.getRoles() : Set.of(Roles.ROLE_EMPLEADO))
                .build();
    }

    @Override
    public UsuarioDTO toUsuarioDto(Usuario usuario) {
        if (usuario == null) return null;

        return UsuarioDTO.builder()
                .id(usuario.getId())
                .nombredto(usuario.getNombre())
                .password(usuario.getContrasena())
                .roles(usuario.getRoles())
                .build();
    }
}
