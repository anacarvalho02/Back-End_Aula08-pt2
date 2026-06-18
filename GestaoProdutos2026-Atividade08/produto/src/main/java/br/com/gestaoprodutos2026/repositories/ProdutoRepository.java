package br.com.gestaoprodutos2026.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gestaoprodutos2026.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
