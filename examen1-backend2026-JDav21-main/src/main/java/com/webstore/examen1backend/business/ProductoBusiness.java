package com.webstore.examen1backend.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webstore.examen1backend.data.CategoriaData;
import com.webstore.examen1backend.data.ProductoData;
import com.webstore.examen1backend.domain.Categoria;
import com.webstore.examen1backend.domain.Producto;
import com.webstore.examen1backend.dto.ProductoDTO;
import com.webstore.examen1backend.dto.ProductoRespuestaDTO;

@Service
public class ProductoBusiness {

    @Autowired
    private ProductoData productoData;

    @Autowired
    private CategoriaData categoriaData;

    public List<Categoria> getCategorias() {
        return categoriaData.getCategorias();
    }

    public int insertarProducto(Producto producto) {
        return productoData.insertar(producto);
    }

    public ProductoRespuestaDTO insertar(ProductoDTO productoDTO) {

        Producto producto = new Producto();

        producto.setNombreProducto(productoDTO.getNombreProducto());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setExistencias(productoDTO.getExistencias());
  
        Categoria categoria = categoriaData.getCategoriaPorId(
                productoDTO.getCategoria().get(0).getCodCategoria()
        );
    
        producto.setCategoria(List.of(categoria));

        for (ProductoDTO.CategoríaDTO categoriaDTO : productoDTO.getCategoria()) {
            Categoria cat = categoriaData.getCategoriaPorId(categoriaDTO.getCodCategoria());
            producto.getCategoria().add(cat);
        }
      
        int resultado = productoData.insertar(producto);

        ProductoRespuestaDTO respuesta = new ProductoRespuestaDTO();
        respuesta.setIdProducto(resultado);
        respuesta.setPrecio(productoDTO.getPrecio());
        respuesta.setMensaje("Producto insertado correctamente");

        return respuesta;
    }
}