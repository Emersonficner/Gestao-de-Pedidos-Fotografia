package br.com.gestao.fotografia.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "TIPO_GASTO")
public class TipoGasto implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "NRO_INT_TIPO_GASTO")
	private Long nroIntTipoGasto;

	@Column(name = "DESCRICAO", length = 255)
	private String descricao;

	@Column(nullable = false)
	private Boolean gastoFixo; // TRUE = é repetido mensalmente

	@Column(name = "VALOR_MENSAL", precision = 10, scale = 2)
	private BigDecimal valorMensal;

	@Column(name = "IND_EXCLUIR_S_N")
	@Convert(converter = IndExcluidoEnumConverter.class)
	private IndExcluidoEnum indExcluido = IndExcluidoEnum.NAO;

	public TipoGasto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TipoGasto(Long nroIntTipoGasto, String descricao, Boolean gastoFixo, BigDecimal valorMensal,
			IndExcluidoEnum indExcluido) {
		super();
		this.nroIntTipoGasto = nroIntTipoGasto;
		this.descricao = descricao;
		this.gastoFixo = gastoFixo;
		this.valorMensal = valorMensal;
		this.indExcluido = indExcluido;
	}

	public Long getNroIntTipoGasto() {
		return nroIntTipoGasto;
	}

	public void setNroIntTipoGasto(Long nroIntTipoGasto) {
		this.nroIntTipoGasto = nroIntTipoGasto;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Boolean getGastoFixo() {
		return gastoFixo;
	}

	public void setGastoFixo(Boolean gastoFixo) {
		this.gastoFixo = gastoFixo;
	}

	public BigDecimal getValorMensal() {
		return valorMensal;
	}

	public void setValorMensal(BigDecimal valorMensal) {
		this.valorMensal = valorMensal;
	}

	public IndExcluidoEnum getIndExcluido() {
		return indExcluido;
	}

	public void setIndExcluido(IndExcluidoEnum indExcluido) {
		this.indExcluido = indExcluido;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nroIntTipoGasto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TipoGasto other = (TipoGasto) obj;
		return Objects.equals(nroIntTipoGasto, other.nroIntTipoGasto);
	}

}
