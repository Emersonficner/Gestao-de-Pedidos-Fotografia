package br.com.gestao.fotografia.DTO;

import br.com.gestao.fotografia.entity.Usuario;

public class UsuarioDTO {
	private Long nroIntUsuario;
	private String usuario;

	public UsuarioDTO() {

	}

	public UsuarioDTO(Usuario usuario) {
		super();
		this.nroIntUsuario = usuario.getNroIntUsuario();
		this.usuario = usuario.getUsuario();

	}

	public Long getNroIntUsuario() {
		return nroIntUsuario;
	}

	public void setNroIntUsuario(Long nroIntUsuario) {
		this.nroIntUsuario = nroIntUsuario;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;

	}

}
