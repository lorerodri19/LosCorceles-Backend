package com.loscorceles.corceles.services;

import com.loscorceles.corceles.dtos.UsuarioDTO;

public interface UsuarioService {
    UsuarioDTO crear(UsuarioDTO dto);

    UsuarioDTO actualizar(String id, UsuarioDTO dto);

    void eliminar(String id);
}
