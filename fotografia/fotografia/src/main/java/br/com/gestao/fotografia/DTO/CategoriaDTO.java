package br.com.gestao.fotografia.DTO;

import br.com.gestao.fotografia.entity.Categoria;

public class CategoriaDTO {

	private String nome;

	public CategoriaDTO() {
	}

	public CategoriaDTO(Categoria categoria) {
		this.nome = categoria.getNome();

	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
