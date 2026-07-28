package com.polimarket.rrhh.api;

public interface IAutorizacion {

    boolean autorizarVendedor(int idVendedor, int idEmpleado);

    boolean estaAutorizado(int idVendedor);
}
