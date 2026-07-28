package com.polimarket.rrhh.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Autorizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAutorizacion;

    private Integer idVendedor;

    private Integer idEmpleado;

    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private EstadoAut estado;

    private LocalDate vigenciaHasta;

    public Autorizacion() {
    }

    public Autorizacion(
            Integer idVendedor,
            Integer idEmpleado,
            LocalDate fecha,
            EstadoAut estado,
            LocalDate vigenciaHasta
    ) {
        this.idVendedor = idVendedor;
        this.idEmpleado = idEmpleado;
        this.fecha = fecha;
        this.estado = estado;
        this.vigenciaHasta = vigenciaHasta;
    }

    public Integer getIdAutorizacion() {
        return idAutorizacion;
    }

    public void setIdAutorizacion(Integer idAutorizacion) {
        this.idAutorizacion = idAutorizacion;
    }

    public Integer getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(Integer idVendedor) {
        this.idVendedor = idVendedor;
    }

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public EstadoAut getEstado() {
        return estado;
    }

    public void setEstado(EstadoAut estado) {
        this.estado = estado;
    }

    public LocalDate getVigenciaHasta() {
        return vigenciaHasta;
    }

    public void setVigenciaHasta(LocalDate vigenciaHasta) {
        this.vigenciaHasta = vigenciaHasta;
    }
}
