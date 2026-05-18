package com.webstore.examen1backend.domain;

import java.util.ArrayList;
import java.util.List;

public class Producto {

    private int idProducto;
    private String nombreProducto;
    private float precio;
    private int existencias;
    private List<Categoria> categoria;


    public Producto() {
        this.categoria = new ArrayList<>();
    }


    public int getIdProducto() {
        return idProducto;
    }
    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }
    public String getNombreProducto() {
        return nombreProducto;
    }
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }
    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }
    public int getExistencias() {
        return existencias;
    }
    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }
    public List<Categoria> getCategoria() {
        return categoria;
    }
    public void setCategoria(List<Categoria> categoria) {
        this.categoria = categoria;
    }

    
    
}
