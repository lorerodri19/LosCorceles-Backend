package com.loscorceles.corceles.mapper;

import com.loscorceles.corceles.dtos.UsuarioDTO;
import com.loscorceles.corceles.models.Usuario;

public interface UsuarioMapper {
    Usuario toUsuario(UsuarioDTO dto);

    UsuarioDTO toUsuarioDto(Usuario usuario);
}
