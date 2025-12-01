package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.time.LocalDate;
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
@Table(name = "CLIENTE")
public class Cliente implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_CLIENTE")
	private Long nroIntCliente;

	@Column(name = "NOME", nullable = false, length = 120)
	private String nome;

	@Column(name = "EMAIL", length = 150)
	private String email;

	@Column(name = "DTH_ANIVERSARIO")
	private LocalDate aniversario;

	@Column(name = "COD_CLIENTE")
	private Long codCliente;

	@Column(name = "TELEFONE", length = 20)
	private String telefone;

	@Column(name = "TXT_OBS", columnDefinition = "TEXT")
	private String observacao;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	// --- Endereço ---
	@Column(name = "RUA")
	private String rua;

	@Column(name = "NUMERO")
	private String numero;

	@Column(name = "BAIRRO")
	private String bairro;

	@Column(name = "CIDADE")
	private String cidade;

	@Column(name = "UF", length = 2)
	private String uf;

	@Column(name = "CEP")
	private String cep;

	// --- Construtores ---
	public Cliente() {
	}

	public Cliente(Long nroIntCliente, String nome, String email, LocalDate aniversario, Long codCliente,
			String telefone, String observacao, IndExcluidoEnum indExcluido, String rua, String numero, String bairro,
			String cidade, String uf, String cep) {

		this.nroIntCliente = nroIntCliente;
		this.nome = nome;
		this.email = email;
		this.aniversario = aniversario;
		this.codCliente = codCliente;
		this.telefone = telefone;
		this.observacao = observacao;
		this.indExcluido = indExcluido;
		this.rua = rua;
		this.numero = numero;
		this.bairro = bairro;
		this.cidade = cidade;
		this.uf = uf;
		this.cep = cep;
	}

	// --- Getters e Setters ---

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Long getNroIntCliente() {
		return nroIntCliente;
	}

	public void setNroIntCliente(Long nroIntCliente) {
		this.nroIntCliente = nroIntCliente;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getAniversario() {
		return aniversario;
	}

	public void setAniversario(LocalDate aniversario) {
		this.aniversario = aniversario;
	}

	public Long getCodCliente() {
		return codCliente;
	}

	public void setCodCliente(Long codCliente) {
		this.codCliente = codCliente;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	public String getRua() {
		return rua;
	}

	public void setRua(String rua) {
		this.rua = rua;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nroIntCliente);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(nroIntCliente, other.nroIntCliente);
	}
}
