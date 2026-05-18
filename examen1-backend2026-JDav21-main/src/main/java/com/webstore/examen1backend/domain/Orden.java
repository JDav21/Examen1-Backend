package com.webstore.examen1backend.domain;

import java.util.Date;

public class Orden {
    private int idOrden;
    private Date fechaOrden;
    private String direccionEnvio;

    public Orden() {
    }
    
    public int getIdOrden() {
        return idOrden;
    }
    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }
    public Date getFechaOrden() {
        return fechaOrden;
    }
    public void setFechaOrden(Date fechaOrden) {
        this.fechaOrden = fechaOrden;
    }
    public String getDireccionEnvio() {
        return direccionEnvio;
    }
    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    

    
}
