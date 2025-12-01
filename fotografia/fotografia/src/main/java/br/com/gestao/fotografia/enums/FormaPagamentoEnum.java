package br.com.gestao.fotografia.enums;

import java.util.Optional;

import br.com.gestao.fotografia.enumattribute.EnumAttribute;
import br.com.gestao.fotografia.enumattribute.EnumAttributeUtil;

public enum FormaPagamentoEnum implements EnumAttribute<Integer> {
	DINHEIRO(1, "Dinheiro"), 
	CARTAO(2 ,"Cartão"),
	PIX(3, "pix");
	

	private String descricao;

	private Integer codigo;

	private FormaPagamentoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static FormaPagamentoEnum get(Integer codigo) throws Exception {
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
	public Integer getCodigo() {
		return codigo;
	}

	public static Optional<FormaPagamentoEnum> obter(final Integer codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigo(FormaPagamentoEnum.class, codigo));
	}

}