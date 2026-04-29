package com.loscorceles.corceles.dtos;

import lombok.Data;

/**DTO
 * se usa para enviar datos al cliente sin exponer la entidad
 */
@Data
public class ProductoDTO {
    private String id;
    private String nombre;
    private double precio;
}
