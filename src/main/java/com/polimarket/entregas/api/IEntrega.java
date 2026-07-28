package com.polimarket.entregas.api;

import com.polimarket.common.dto.EntregaDTO;

import java.time.LocalDate;

public interface IEntrega {

    EntregaDTO registrarEntrega(int idVenta, String direccion);

    boolean programarEntrega(int idEntrega, LocalDate fecha);
}
