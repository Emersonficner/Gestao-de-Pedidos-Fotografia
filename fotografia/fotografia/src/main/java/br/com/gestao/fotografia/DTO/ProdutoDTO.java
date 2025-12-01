package br.com.gestao.fotografia.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import br.com.gestao.fotografia.entity.Produto;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public class ProdutoDTO {

	private Long id;
	private String nome;
	private String descricao;
	private BigDecimal preco;
	private LocalDateTime dataCadastro;

	private CategoriaDTO categoria;

	private IndExcluidoEnum indExcluido;

	public ProdutoDTO(Produto produto) {
		this.id = produto.getNroIntIProduto();
		this.nome = produto.getNome();
		this.descricao = produto.getDescricao();
		this.preco = produto.getPreco();
		this.dataCadastro = produto.getDataCadastro();
		this.indExcluido = produto.getIndExcluido();

		// Agora usando DTO corretamente
		if (produto.getCategoria() != null) {
			this.categoria = new CategoriaDTO(produto.getCategoria());
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public LocalDateTime getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(LocalDateTime dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	public CategoriaDTO getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaDTO categoria) {
		this.categoria = categoria;
	}

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

}
