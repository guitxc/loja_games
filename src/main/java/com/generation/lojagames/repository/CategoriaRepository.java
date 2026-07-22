package com.generation.lojagames.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.lojagames.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> { // Defini as buscas padroes de API, por ID, GetAll e etec
	
	public List<Categoria> findAllByTipoContainingIgnoreCase(String tipo); // Aqui cria uma busca personalizada por Tipo
	
	public List<Categoria> findAllByDescricaoContainingIgnoreCase(String descricao); // Aqui por descricao
}
