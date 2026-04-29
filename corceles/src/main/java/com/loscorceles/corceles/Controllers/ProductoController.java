package com.loscorceles.corceles.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loscorceles.corceles.dtos.ProductoDTO;
import com.loscorceles.corceles.services.ProductoService;

/**controller */
@RestController
@RequestMapping("/productos")
public class ProductoController {
    @Autowired
    private ProductoService service;
    /**endpoint para buscar por id */
    @GetMapping("/id/{id}")
    public ProductoDTO
    buscarPorId(@PathVariable String id){
        return service.buscarporId(id);
    }
    /**endpoint para buscar por nombre*/
     @GetMapping("/nombre/{nombre}")
    public ProductoDTO
    buscarPorNombre(@PathVariable String nombre){
        return service.buscarPorNombre(nombre);
    }
}
