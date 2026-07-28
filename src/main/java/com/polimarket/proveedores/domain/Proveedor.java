package com.polimarket.proveedores.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Proveedor {

    @Id
    private Integer idProveedor;

    private String nombre;

    private String contacto;

    public Proveedor() {
    }

    public Proveedor(Integer idProveedor, String nombre, String contacto) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.contacto = contacto;
    }

    public Integer getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Integer idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }
}
