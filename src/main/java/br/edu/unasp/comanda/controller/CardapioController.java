package br.edu.unasp.comanda.controller;

import br.edu.unasp.comanda.dto.CategoriaResponse;
import br.edu.unasp.comanda.dto.PratoResponse;
import br.edu.unasp.comanda.service.CardapioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cardapio")
@RequiredArgsConstructor
@Tag(name = "Cardápio (público)")
public class CardapioController {

    private final CardapioService cardapioService;

    @GetMapping
    public Page<PratoResponse> listar(@RequestParam(required = false) Long categoriaId,
                                      @PageableDefault(size = 50, sort = "nome") Pageable pageable) {
        return cardapioService.listar(categoriaId, pageable);
    }

    @GetMapping("/categorias")
    public Page<CategoriaResponse> categorias(@PageableDefault(size = 100, sort = "ordem") Pageable pageable) {
        return cardapioService.categorias(pageable);
    }

    @GetMapping("/{id}")
    public PratoResponse detalhar(@PathVariable Long id) {
        return cardapioService.detalhar(id);
    }
}
