package br.com.gestao.fotografia.enums;

import java.util.Optional;

import br.com.gestao.fotografia.enumattribute.EnumAttribute;
import br.com.gestao.fotografia.enumattribute.EnumAttributeUtil;

public enum IndSituacaoPedidoEnum implements EnumAttribute<String> {
	PAGO_PARCIAL("PP", "Pago Parcial"), 
	AGENDADO("A", "Agendado"),
	PAGO_TOTAL("PT", "Pago Total");

	private String descricao;

	private String codigo;

	private IndSituacaoPedidoEnum(String codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static IndSituacaoPedidoEnum get(String codigo) throws Exception {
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
	public String getCodigo() {
		return codigo;
	}

	public static Optional<IndSituacaoPedidoEnum> obter(final String codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigo(IndSituacaoPedidoEnum.class, codigo));
	}

}