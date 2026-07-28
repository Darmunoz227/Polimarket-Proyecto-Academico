package com.polimarket.entregas.api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ProgramarEntregaRequest(
        @NotNull LocalDate fecha
) {
}
