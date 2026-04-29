package com.loscorceles.corceles.services;
/** SERVICE
 * define las operaciones del negocio
 */

import com.loscorceles.corceles.dtos.ProductoDTO;

public interface ProductoService {
/**buscar producto por id(codigo) */
ProductoDTO buscarporId(String id);
/**Buscar producto por nombre */
ProductoDTO buscarPorNombre(String nombre);
}
