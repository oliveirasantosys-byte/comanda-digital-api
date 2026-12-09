package br.edu.unasp.comanda.dto;

import br.edu.unasp.comanda.model.Categoria;

public record CategoriaResponse(Long id, String nome, String descricao, Integer ordem) {
    public static CategoriaResponse de(Categoria c) {
        return new CategoriaResponse(c.getId(), c.getNome(), c.getDescricao(), c.getOrdem());
    }
}
