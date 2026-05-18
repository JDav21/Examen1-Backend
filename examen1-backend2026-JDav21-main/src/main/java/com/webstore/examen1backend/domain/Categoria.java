package com.webstore.examen1backend.domain;

public class Categoria {
    private int codCategoria;
    private String descripcion;

    public Categoria() {
    }
    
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
