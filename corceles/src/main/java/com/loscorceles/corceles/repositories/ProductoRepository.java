package com.loscorceles.corceles.repositories;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.loscorceles.corceles.models.Producto;

/**repositorio
 * maneja la base de datos
 */
public interface ProductoRepository extends MongoRepository<Producto, String> {
    /**Buscar por nombre */
    Optional<Producto>findByNombre(String nombre);

}
