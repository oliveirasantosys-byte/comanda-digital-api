package br.edu.unasp.comanda.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ItemPedidoRequest(
        @NotNull Long pratoId,
        @NotNull @Min(1) @Max(50) Integer quantidade,
        @Size(max = 255) String observacoes) {}
