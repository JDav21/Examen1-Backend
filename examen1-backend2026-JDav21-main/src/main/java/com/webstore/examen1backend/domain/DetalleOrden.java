package com.webstore.examen1backend.domain;

public class DetalleOrden {
    private float cantidad;
    private float subtotal;

    public DetalleOrden() {
    }
    
    public float getCantidad() {
        return cantidad;
    }
    public void setCantidad(float cantidad) {
        this.cantidad = cantidad;
    }
    public float getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }

    
}
