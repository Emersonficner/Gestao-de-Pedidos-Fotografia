package br.com.gestao.fotografia.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import br.com.gestao.fotografia.enumattribute.IndExcluidoEnumConverter;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class Usuario implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_USUARIO")
	private Long nroIntUsuario;

	@Column(name = "USUARIO")
	private String usuario;

	@Column(name = "SENHA", length = 64)
	private String senha;

	@Transient
	@JsonInclude(Include.NON_NULL)
	private String token;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	public Usuario() {

	}

	public Usuario(Long nroIntUsuario, String usuario, String senha, String token, IndExcluidoEnum indExcluido) {
		super();
		this.nroIntUsuario = nroIntUsuario;
		this.usuario = usuario;
		this.senha = senha;
		this.token = token;
		this.indExcluido = indExcluido;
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

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	public Usuario(Long nroIntUsuario) {
		super();
		this.nroIntUsuario = nroIntUsuario;
	}

}
