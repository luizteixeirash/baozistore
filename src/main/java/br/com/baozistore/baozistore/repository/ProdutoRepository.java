package br.com.baozistore.baozistore.repository;

import br.com.baozistore.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}