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
import com.webstore.examen1backend.domain.Categoria;

@Repository
public class CategoriaData {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Transactional(readOnly = true)
    public List<Categoria> getCategorias() {

        String sql = """
            SELECT cod_categoria, descripcion
            FROM Categoria
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Categoria categoria = new Categoria();
            categoria.setCodCategoria(rs.getInt("cod_categoria"));
            categoria.setDescripcion(rs.getString("descripcion"));
            return categoria;
        });
    }

    @Transactional(readOnly = true)
    public Categoria getCategoriaPorId(int codCategoria) {

        String sql = """
            SELECT cod_categoria, descripcion
            FROM Categoria
            WHERE cod_categoria = ?
        """;

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Categoria categoria = new Categoria();
            categoria.setCodCategoria(rs.getInt("cod_categoria"));
            categoria.setDescripcion(rs.getString("descripcion"));
            return categoria;
        }, codCategoria);
    }

}

