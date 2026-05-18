package com.webstore.examen1backend.data;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.webstore.examen1backend.domain.Producto;

@Repository
public class ProductoData {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional
    public int insertar(Producto producto) {


        String sqlProducto = """
            INSERT INTO Producto (nombre, precio, existencias)
            VALUES (?, ?, ?)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                sqlProducto,
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, producto.getNombreProducto());
            ps.setFloat(2, producto.getPrecio());
            ps.setInt(4, producto.getExistencias());
            return ps;
        }, keyHolder);

        int idProducto = keyHolder.getKey().intValue();

        String sqlCategoria = """
            INSERT INTO Producto_Categoria (id_producto, cod_categoria)
            VALUES (?, ?)
                """;

        producto.getCategoria().forEach(categoria -> {
            jdbcTemplate.update(sqlCategoria, idProducto, categoria.getCodCategoria());
        });

        return idProducto;
    }

}

