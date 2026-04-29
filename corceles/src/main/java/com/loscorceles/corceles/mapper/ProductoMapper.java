package com.loscorceles.corceles.mapper;
/**Mapper
 * convierte entre Entity <-> DTO
 */

import com.loscorceles.corceles.dtos.ProductoDTO;
import com.loscorceles.corceles.models.Producto;

public interface ProductoMapper {
/**convierte entity -> DTO */
ProductoDTO toproductoDTO(Producto producto);
/**corviente DTO -> entity */
Producto toproducto(ProductoDTO productoDTO);
}
