package com.polimarket.entregas.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEntrega;

    private Integer idVenta;

    private LocalDate fecha;

    private String direccion;

    @Enumerated(EnumType.STRING)
    private EstadoEnt estado;

    public Entrega() {
    }

    public Entrega(Integer idVenta, LocalDate fecha, String direccion, EstadoEnt estado) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.direccion = direccion;
        this.estado = estado;
    }

    public Integer getIdEntrega() {
        return idEntrega;
    }

    public void setIdEntrega(Integer idEntrega) {
        this.idEntrega = idEntrega;
    }

    public Integer getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Integer idVenta) {
        this.idVenta = idVenta;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public EstadoEnt getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnt estado) {
        this.estado = estado;
    }
}
