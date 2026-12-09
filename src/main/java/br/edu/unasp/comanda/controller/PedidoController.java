package br.edu.unasp.comanda.controller;

import br.edu.unasp.comanda.dto.PedidoRequest;
import br.edu.unasp.comanda.dto.PedidoResponse;
import br.edu.unasp.comanda.service.PedidoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CLIENTE')")
@Tag(name = "Pedidos (cliente)")
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse criar(@Valid @RequestBody PedidoRequest req, Authentication auth) {
        return pedidoService.criar(auth.getName(), req);
    }

    @GetMapping("/meus")
    public Page<PedidoResponse> meus(Authentication auth,
                                     @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return pedidoService.meus(auth.getName(), pageable);
    }

    @GetMapping("/{id}/status")
    public PedidoResponse status(@PathVariable Long id, Authentication auth) {
        return pedidoService.status(auth.getName(), id);
    }
}
