package br.edu.unasp.comanda.dto;

public record AuthResponse(String token, String tipo, UsuarioResponse usuario) {}
