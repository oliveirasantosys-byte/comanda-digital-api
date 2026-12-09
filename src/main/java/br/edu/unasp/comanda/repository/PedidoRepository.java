package br.edu.unasp.comanda.repository;

import br.edu.unasp.comanda.model.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    Page<Pedido> findByClienteId(Long clienteId, Pageable pageable);

    @EntityGraph(attributePaths = {"itens", "itens.prato"})
    Optional<Pedido> findByIdAndClienteId(Long id, Long clienteId);
}
