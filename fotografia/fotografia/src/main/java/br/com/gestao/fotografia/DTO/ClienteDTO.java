package br.com.gestao.fotografia.DTO;

import br.com.gestao.fotografia.entity.Cliente;

public class ClienteDTO {

    private Long id;
    private String nome;

    public ClienteDTO(Cliente cliente) {
        this.id = cliente.getNroIntCliente();
        this.nome = cliente.getNome();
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
    
}

