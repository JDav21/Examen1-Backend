package com.webstore.examen1backend.mapper;

import com.webstore.examen1backend.dto.ProductoDTO;
import com.webstore.examen1backend.domain.Categoria;
import com.webstore.examen1backend.domain.Producto; 


public class ProductoMapper {

    public static Producto toDomain(ProductoDTO dto) {
        
        Producto producto = new Producto();
        producto.setNombreProducto(dto.getNombreProducto());
        producto.setPrecio(dto.getPrecio());    
        producto.setExistencias(dto.getExistencias());

        producto.getCategoria().get(0).setCodCategoria(dto.getCategoria().get(0).getCodCategoria());

        for(ProductoDTO.CategoríaDTO categoriaDTO : dto.getCategoria()) {
            Categoria categoria = new Categoria();
            categoria.setCodCategoria(categoriaDTO.getCodCategoria());
            categoria.setDescripcion(categoriaDTO.getDescripcion());
            producto.getCategoria().add(categoria);
        }

        return producto;

        
    }
    
}
