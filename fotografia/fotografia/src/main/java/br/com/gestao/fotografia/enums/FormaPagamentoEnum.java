package br.com.gestao.fotografia.enums;

import java.util.Optional;

import br.com.gestao.fotografia.enumattribute.EnumAttribute;
import br.com.gestao.fotografia.enumattribute.EnumAttributeUtil;

public enum FormaPagamentoEnum implements EnumAttribute<String> {
	DINHEIRO("D", "Dinheiro"), 
	CARTAO("C", "Cartão"),
	PIX("P", "pix");
	

	private String descricao;

	private String codigo;

	private FormaPagamentoEnum(String codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static FormaPagamentoEnum get(String codigo) throws Exception {
		if (codigo != null) {
			for (FormaPagamentoEnum obj : FormaPagamentoEnum.values()) {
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

	public static Optional<FormaPagamentoEnum> obter(final String codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigo(FormaPagamentoEnum.class, codigo));
	}

}