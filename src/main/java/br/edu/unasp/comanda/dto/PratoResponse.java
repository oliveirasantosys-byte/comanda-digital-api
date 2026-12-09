package br.edu.unasp.comanda.dto;

import br.edu.unasp.comanda.model.Prato;

import java.math.BigDecimal;

public record PratoResponse(Long id, String nome, String descricao, String fotoUrl, BigDecimal precoVenda,
                            Integer tempoPreparoMin, Long categoriaId, String categoria) {
    public static PratoResponse de(Prato p) {
        return new PratoResponse(p.getId(), p.getNome(), p.getDescricao(), p.getFotoUrl(), p.getPrecoVenda(),
                p.getTempoPreparoMin(), p.getCategoria().getId(), p.getCategoria().getNome());
    }
}
