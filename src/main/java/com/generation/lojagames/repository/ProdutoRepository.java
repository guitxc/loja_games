package com.generation.lojagames.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.lojagames.model.Produto;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findAllByNomeContainingIgnoreCase(String nome);

    List<Produto> findAllByPlataformaContainingIgnoreCase(String plataforma);

    List<Produto> findAllByPrecoLessThanEqual(BigDecimal preco);
    
    List<Produto> findAllByPrecoGreaterThanEqual(BigDecimal preco);
}
