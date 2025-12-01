package br.com.gestao.fotografia.enums;

import java.util.Optional;

import br.com.gestao.fotografia.enumattribute.EnumAttribute;
import br.com.gestao.fotografia.enumattribute.EnumAttributeUtil;

public enum IndSituacaoPedidoEnum implements EnumAttribute<Integer> {
	PAGO_PARCIAL(1, "Pago Parcial"), 
	AGENDADO(2, "Agendado"),
	PAGO_TOTAL(3, "Pago Total");

	private String descricao;

	private Integer codigo;

	private IndSituacaoPedidoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static IndSituacaoPedidoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (IndSituacaoPedidoEnum obj : IndSituacaoPedidoEnum.values()) {
				if (obj.codigo.equals(codigo)) {
					return obj;
				}
			}
		}
		throw new Exception("TipoEnum informado inválido: " + codigo);
	}

	@Override
	public String getDescricao() {
		return descricao;
	}

	@Override
	public Integer getCodigo() {
		return codigo;
	}

	public static Optional<IndSituacaoPedidoEnum> obter(final Integer codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigo(IndSituacaoPedidoEnum.class, codigo));
	}

}