package com.polimarket.ventas.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Vendedor {

    @Id
    private Integer idVendedor;

    private String nombre;

    private String documento;

    private boolean autorizado;

    public Vendedor() {
    }

    public Vendedor(Integer idVendedor, String nombre, String documento, boolean autorizado) {
        this.idVendedor = idVendedor;
        this.nombre = nombre;
        this.documento = documento;
        this.autorizado = autorizado;
    }

    public Integer getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(Integer idVendedor) {
        this.idVendedor = idVendedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public boolean isAutorizado() {
        return autorizado;
    }

    public void setAutorizado(boolean autorizado) {
        this.autorizado = autorizado;
    }
}
