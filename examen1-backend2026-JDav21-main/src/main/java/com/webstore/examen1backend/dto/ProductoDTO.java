package com.webstore.examen1backend.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductoDTO {

    private String nombreProducto;
    private float precio;
    private int existencias;
    private List<CategoríaDTO> categoria;

     public List<CategoríaDTO> getCategoria() {
        return categoria;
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

     public void setCategoria(List<CategoríaDTO> categoria) {
        this.categoria = categoria;
    }

    

    public static class CategoríaDTO {
        private int codCategoria;
        private String descripcion;
        
        public int getCodCategoria() {
            return codCategoria;
        }
        public void setCodCategoria(int codCategoria) {
            this.codCategoria = codCategoria;
        }
        public String getDescripcion() {
            return descripcion;
        }
        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
        }
    }





}
