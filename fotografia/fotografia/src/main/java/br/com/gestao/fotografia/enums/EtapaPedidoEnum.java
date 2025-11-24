package br.com.gestao.fotografia.enums;

import java.util.Optional;

import br.com.gestao.fotografia.enumattribute.EnumAttribute;
import br.com.gestao.fotografia.enumattribute.EnumAttributeUtil;

public enum EtapaPedidoEnum implements EnumAttribute<Integer> {
	EMISSAO(1, "Emissão"), // Gerente
	AGUARDANDO_SELECAO(2, "Aguardando Seleção"), // Gerente
	EM_EDICAO(3, "Em Edição"), // programador
	AGUARDANDO_APROVACAO(4, "Aguardando Aprovação "), // programador
	IMPRESSAO(5, "Impressão"), // Líder do corte
	PRONTO_PARA_RETIRADA(6, "PRONTO_PARA_RETIRADA");// Gerente

	private String descricao;

	private Integer codigo;

	private EtapaPedidoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static EtapaPedidoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (EtapaPedidoEnum obj : EtapaPedidoEnum.values()) {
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

	public static Optional<EtapaPedidoEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(EtapaPedidoEnum.class, codigo));
	}

}