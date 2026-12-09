package br.edu.unasp.comanda.dto;

import br.edu.unasp.comanda.model.Usuario;

/** Nunca inclui senha (RNF01). */
public record UsuarioResponse(Long id, String nome, String email, String perfil, String telefone, String endereco) {
    public static UsuarioResponse de(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNome(), u.getEmail(), u.getPerfil().name(), u.getTelefone(), u.getEndereco());
    }
}
