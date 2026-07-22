package com.generation.lojagames.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity // Avisa o Spring que é uma tabela
@Table(name = "categorias") // Permite personalizar a tabela
public class Categoria {
	
	@Id // Avisa ao Spring que é a chave primaria
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Avisa ao Spring para utilizar a estrategia de auto incremento
	private Long id;
	
	@NotBlank(message = "O atributo Tipo é Obrigatório") // Diz que uma String é Obrigatório 
	@Size(max = 100, message = "Deve ter no Maximo 100 caracteres")
	private String tipo;
	
	@NotBlank(message = "O atributo Descrição é Obrigatório") // Diz que uma String é Obrigatório 
	@Size(max = 500, message = "Deve ter no Maximo 500 caracteres") // Define a Quantidade de Caracteres
	private String descricao;
	
	@OneToMany( // Um para muitos UMA categoria ligada a N PRODUTOS
			fetch = FetchType.LAZY // Busca os dados relacionados no banco de dados
			, mappedBy = "categoria" // Diz ao Spring onde esta a chave estrangeira
			, cascade = CascadeType.REMOVE) // Se deletar a categoria todos os produtos são deletados juntos
	
	@JsonIgnoreProperties( // Não deixa a API ficar com erro infinito
			value = "categoria" // Diz para esconder o atributo categoria, e impede o loop infinito
			, allowSetters = true) // Ela avisa: "Tudo bem esconder o atributo no momento de ler os dados (método GET), mas permita que a API receba (Set) a categoria quando formos salvar um novo produto (métodos POST ou PUT)"
	private List<Produto> produto;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public List<Produto> getProduto() {
		return produto;
	}

	public void setProduto(List<Produto> produto) {
		this.produto = produto;
	}
	
	
	
}
