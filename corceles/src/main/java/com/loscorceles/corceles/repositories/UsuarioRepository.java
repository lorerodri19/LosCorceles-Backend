package com.loscorceles.corceles.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.loscorceles.corceles.models.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    boolean existsByNombre(String nombre);
}
