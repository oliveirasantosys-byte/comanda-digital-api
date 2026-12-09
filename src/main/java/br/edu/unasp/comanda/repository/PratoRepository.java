package br.edu.unasp.comanda.repository;

import br.edu.unasp.comanda.model.Prato;
import br.edu.unasp.comanda.model.StatusPrato;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PratoRepository extends JpaRepository<Prato, Long> {

    @EntityGraph(attributePaths = "categoria")
    Page<Prato> findByStatus(StatusPrato status, Pageable pageable);

    @EntityGraph(attributePaths = "categoria")
    Page<Prato> findByStatusAndCategoriaId(StatusPrato status, Long categoriaId, Pageable pageable);

    @EntityGraph(attributePaths = "categoria")
    Optional<Prato> findByIdAndStatus(Long id, StatusPrato status);
}
