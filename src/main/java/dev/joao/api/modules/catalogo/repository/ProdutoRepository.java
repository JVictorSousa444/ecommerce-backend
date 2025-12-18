package dev.joao.api.modules.catalogo.repository;

import dev.joao.api.modules.catalogo.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
