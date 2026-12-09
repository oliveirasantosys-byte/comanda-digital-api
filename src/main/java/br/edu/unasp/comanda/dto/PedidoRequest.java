package br.edu.unasp.comanda.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PedidoRequest(
        @NotBlank @Size(max = 255) String enderecoEntrega,
        @Size(max = 500) String observacoes,
        @NotEmpty @Valid List<ItemPedidoRequest> itens) {}
