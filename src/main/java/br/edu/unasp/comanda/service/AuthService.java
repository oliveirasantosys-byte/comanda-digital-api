package br.edu.unasp.comanda.service;

import br.edu.unasp.comanda.dto.*;
import br.edu.unasp.comanda.exception.ConflitoException;
import br.edu.unasp.comanda.exception.CredenciaisInvalidasException;
import br.edu.unasp.comanda.model.Perfil;
import br.edu.unasp.comanda.model.StatusRegistro;
import br.edu.unasp.comanda.model.Usuario;
import br.edu.unasp.comanda.repository.UsuarioRepository;
import br.edu.unasp.comanda.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /** RF-039 + RN10: cadastro público cria sempre perfil CLIENTE; e-mail único (409). */
    @Transactional
    public AuthResponse registrar(RegisterRequest req) {
        String email = req.email().trim().toLowerCase();
        if (usuarioRepository.existsByEmail(email)) {
            throw new ConflitoException("E-mail já cadastrado");
        }
        Usuario u = new Usuario();
        u.setNome(req.nome().trim());
        u.setEmail(email);
        u.setSenhaHash(passwordEncoder.encode(req.senha()));
        u.setTelefone(req.telefone());
        u.setEndereco(req.endereco());
        u.setPerfil(Perfil.CLIENTE);
        usuarioRepository.save(u);
        return montar(u);
    }

    /** RF-038: login para todos os perfis. */
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest req) {
        Usuario u = usuarioRepository.findByEmail(req.email().trim().toLowerCase())
                .filter(x -> x.getStatus() == StatusRegistro.ATIVO)
                .filter(x -> passwordEncoder.matches(req.senha(), x.getSenhaHash()))
                .orElseThrow(CredenciaisInvalidasException::new);
        return montar(u);
    }

    private AuthResponse montar(Usuario u) {
        return new AuthResponse(jwtService.gerarToken(u), "Bearer", UsuarioResponse.de(u));
    }
}
