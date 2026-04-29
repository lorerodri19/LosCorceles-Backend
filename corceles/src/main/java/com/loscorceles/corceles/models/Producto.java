package com.loscorceles.corceles.models;
/**Modelo
 *representa uana coleccion en mongoDB (como una tabla).
 */

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
@Document(collection = "productos")
@Data
public class Producto {
    @Id
    private String id;
    private String nombre;
    private double precio;
}
