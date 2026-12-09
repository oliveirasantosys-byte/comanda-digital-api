package br.edu.unasp.comanda.repository;

import br.edu.unasp.comanda.model.Categoria;
import br.edu.unasp.comanda.model.StatusRegistro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    Page<Categoria> findByStatus(StatusRegistro status, Pageable pageable);
}
