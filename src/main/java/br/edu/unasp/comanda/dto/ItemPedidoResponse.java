package br.edu.unasp.comanda.dto;

import br.edu.unasp.comanda.model.PedidoItem;

import java.math.BigDecimal;

public record ItemPedidoResponse(Long pratoId, String nome, Integer quantidade, BigDecimal precoUnitario, String observacoes) {
    public static ItemPedidoResponse de(PedidoItem i) {
        return new ItemPedidoResponse(i.getPrato().getId(), i.getPrato().getNome(), i.getQuantidade(),
                i.getPrecoUnitario(), i.getObservacoes());
    }
}
