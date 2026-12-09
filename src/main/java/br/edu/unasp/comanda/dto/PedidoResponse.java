package br.edu.unasp.comanda.dto;

import br.edu.unasp.comanda.model.Pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(Long id, String status, BigDecimal valorTotal, String enderecoEntrega,
                             String observacoes, LocalDateTime createdAt, List<ItemPedidoResponse> itens) {
    public static PedidoResponse de(Pedido p) {
        return new PedidoResponse(p.getId(), p.getStatus().name(), p.getValorTotal(), p.getEnderecoEntrega(),
                p.getObservacoes(), p.getCreatedAt(),
                p.getItens().stream().map(ItemPedidoResponse::de).toList());
    }
}
