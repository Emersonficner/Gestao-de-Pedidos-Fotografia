package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

import br.com.gestao.fotografia.enumattribute.IndExcluidoEnumConverter;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRODUTO")
public class Produto implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_PRODUTO")
	private Long nroIntIProduto;

	@Column(name = "NOME", nullable = false, length = 150)
	private String nome;

	@Column(name = "DESCRICAO", columnDefinition = "TEXT")
	private String descricao;

	@Column(name = "PRECO", precision = 10, scale = 2)
	private BigDecimal preco;

	@Column(name = "DT_CADASTRO")
	private LocalDateTime dataCadastro = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "ID_CATEGORIA")
	private Categoria categoria;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	public Produto() {
		super();
	}

	public Produto(Long nroIntIProduto, String nome, String descricao, BigDecimal preco, LocalDateTime dataCadastro,
			Categoria categoria, IndExcluidoEnum indExcluido) {
		super();
		this.nroIntIProduto = nroIntIProduto;
		this.nome = nome;
		this.descricao = descricao;
		this.preco = preco;
		this.dataCadastro = dataCadastro;
		this.categoria = categoria;
		this.indExcluido = indExcluido;
	}

	public Long getNroIntIProduto() {
		return nroIntIProduto;
	}

	public void setNroIntIProduto(Long nroIntIProduto) {
		this.nroIntIProduto = nroIntIProduto;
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

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nroIntIProduto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Produto other = (Produto) obj;
		return Objects.equals(nroIntIProduto, other.nroIntIProduto);
	}
}
