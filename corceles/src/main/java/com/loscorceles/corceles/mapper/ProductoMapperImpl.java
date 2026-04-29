package com.loscorceles.corceles.mapper;

import org.springframework.stereotype.Component;

import com.loscorceles.corceles.dtos.ProductoDTO;
import com.loscorceles.corceles.models.Producto;

/**Implementacion del mapper
 * aqui se hace la conservacion real de datos 
 */
@Component
public class ProductoMapperImpl implements ProductoMapper {
    @Override
    public ProductoDTO toproductoDTO(Producto producto) {
        /**validacion por si viene null */
        if (producto == null) {
            return null;
        }
            /**convertimos entity -> DTO */
            ProductoDTO productoDTO = new ProductoDTO();
            productoDTO.setId(producto.getId());
            productoDTO.setNombre(producto.getNombre());
            productoDTO.setPrecio(producto.getPrecio());
            return productoDTO;
        }
        @Override
        public Producto toproducto(ProductoDTO productoDTO){
            if (productoDTO == null) {
                return null;
            }
                /**convertimos DTO ->ENTITY */
                Producto producto = new Producto();
                producto.setId(productoDTO.getId());
                producto.setNombre(productoDTO.getNombre());
                producto.setPrecio(productoDTO.getPrecio());
                return producto;
                
            }
        }
    


