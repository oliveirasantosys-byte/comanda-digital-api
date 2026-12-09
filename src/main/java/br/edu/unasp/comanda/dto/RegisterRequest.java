package br.edu.unasp.comanda.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Size(max = 120) String nome,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, max = 72) String senha,
        @NotBlank @Size(max = 20) String telefone,
        @NotBlank @Size(max = 255) String endereco) {}
