package br.edu.unasp.comanda.service;

import br.edu.unasp.comanda.dto.CategoriaResponse;
import br.edu.unasp.comanda.dto.PratoResponse;
import br.edu.unasp.comanda.exception.RecursoNaoEncontradoException;
import br.edu.unasp.comanda.model.StatusPrato;
import br.edu.unasp.comanda.model.StatusRegistro;
import br.edu.unasp.comanda.repository.CategoriaRepository;
import br.edu.unasp.comanda.repository.PratoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CardapioService {

    private final PratoRepository pratoRepository;
    private final CategoriaRepository categoriaRepository;

    /** RN09: o cardápio público só exibe pratos ATIVOS. */
    @Transactional(readOnly = true)
    public Page<PratoResponse> listar(Long categoriaId, Pageable pageable) {
        var page = (categoriaId == null)
                ? pratoRepository.findByStatus(StatusPrato.ATIVO, pageable)
                : pratoRepository.findByStatusAndCategoriaId(StatusPrato.ATIVO, categoriaId, pageable);
        return page.map(PratoResponse::de);
    }

    @Transactional(readOnly = true)
    public PratoResponse detalhar(Long id) {
        return pratoRepository.findByIdAndStatus(id, StatusPrato.ATIVO)
                .map(PratoResponse::de)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Prato não encontrado"));
    }

    @Transactional(readOnly = true)
    public Page<CategoriaResponse> categorias(Pageable pageable) {
        return categoriaRepository.findByStatus(StatusRegistro.ATIVO, pageable).map(CategoriaResponse::de);
    }
}
