package com.loscorceles.corceles.services;
/**Implementacion del service 
 * aqui vala logica del negocio
*/

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.loscorceles.corceles.dtos.ProductoDTO;
import com.loscorceles.corceles.mapper.ProductoMapper;
import com.loscorceles.corceles.repositories.ProductoRepository;
@Service
public class ProductoServiceImpl implements ProductoService{
    @Autowired
    private ProductoRepository repository;

    @Autowired 
    private ProductoMapper mapper;
    @Override
    public ProductoDTO buscarporId(String id){
        /**buscar en la BD -> contierte->devuelve DTO */
        return repository.findById(id)
            .map(mapper::toproductoDTO)
            .orElse(null);
        
    }
    @Override 
    public ProductoDTO buscarPorNombre (String nombre){
        return repository.findByNombre(nombre)
            .map(mapper::toproductoDTO)
            .orElse(null);
    }
}
