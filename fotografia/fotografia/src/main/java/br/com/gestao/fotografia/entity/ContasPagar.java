package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

import br.com.gestao.fotografia.enumattribute.IndExcluidoEnumConverter;
import br.com.gestao.fotografia.enumattribute.IndSituacaoPedidoEnumConverter;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.enums.IndSituacaoPedidoEnum;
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
@Table(name = "CONTAS_PAGAR")
public class ContasPagar implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_CONTAS_PAGAR")
	private Long nroIntContasPagar;

	@ManyToOne
	@JoinColumn(name = "TIPO_GASTO_ID")
	private TipoGasto tipoGasto;

	@Column(name = "VALOR", precision = 10, scale = 2)
	private BigDecimal valor;

	@Column(name = "DATA_VENCIMENTO", nullable = false)
	private LocalDate dataVencimento;

	@Column(name = "IND_SITUACAO")
	@Convert(converter = IndSituacaoPedidoEnumConverter.class)
	private IndSituacaoPedidoEnum situacao;

	@Column(name = "DESCRICAO", length = 255)
	private String descricao;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	public ContasPagar() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ContasPagar(Long nroIntContasPagar, TipoGasto tipoGasto, BigDecimal valor, LocalDate dataVencimento,
			IndSituacaoPedidoEnum situacao, String descricao, IndExcluidoEnum indExcluido) {
		super();
		this.nroIntContasPagar = nroIntContasPagar;
		this.tipoGasto = tipoGasto;
		this.valor = valor;
		this.dataVencimento = dataVencimento;
		this.situacao = situacao;
		this.descricao = descricao;
		this.indExcluido = indExcluido;
	}

	public Long getNroIntContasPagar() {
		return nroIntContasPagar;
	}

	public void setNroIntContasPagar(Long nroIntContasPagar) {
		this.nroIntContasPagar = nroIntContasPagar;
	}

	public TipoGasto getTipoGasto() {
		return tipoGasto;
	}

	public void setTipoGasto(TipoGasto tipoGasto) {
		this.tipoGasto = tipoGasto;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public LocalDate getDataVencimento() {
		return dataVencimento;
	}

	public void setDataVencimento(LocalDate dataVencimento) {
		this.dataVencimento = dataVencimento;
	}

	public IndSituacaoPedidoEnum getSituacao() {
		return situacao;
	}

	public void setSituacao(IndSituacaoPedidoEnum situacao) {
		this.situacao = situacao;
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
		return Objects.hash(nroIntContasPagar);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ContasPagar other = (ContasPagar) obj;
		return Objects.equals(nroIntContasPagar, other.nroIntContasPagar);
	}

}
