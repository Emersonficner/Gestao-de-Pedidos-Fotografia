package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.util.Objects;

import br.com.gestao.fotografia.enumattribute.IndExcluidoEnumConverter;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CATEGORIA")
public class Categoria implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_CATEGORIA")
	private Long nroIntCategoria;

	@Column(name = "NOME", nullable = false, length = 100)
	private String nome;

	@Column(name = "DESCRICAO", length = 255)
	private String descricao;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	public Categoria() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Categoria(Long nroIntCategoria, String nome, String descricao, IndExcluidoEnum indExcluido) {
		super();
		this.nroIntCategoria = nroIntCategoria;
		this.nome = nome;
		this.descricao = descricao;
		this.indExcluido = indExcluido;
	}

	public Long getNroIntCategoria() {
		return nroIntCategoria;
	}

	public void setNroIntCategoria(Long nroIntCategoria) {
		this.nroIntCategoria = nroIntCategoria;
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

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nroIntCategoria);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Categoria other = (Categoria) obj;
		return Objects.equals(nroIntCategoria, other.nroIntCategoria);
	}
}
