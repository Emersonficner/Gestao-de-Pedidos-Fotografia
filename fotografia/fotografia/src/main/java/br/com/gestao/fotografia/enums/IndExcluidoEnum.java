package br.com.gestao.fotografia.enums;

import java.util.Optional;

import br.com.gestao.fotografia.enumattribute.EnumAttribute;
import br.com.gestao.fotografia.enumattribute.EnumAttributeUtil;

public enum IndExcluidoEnum implements EnumAttribute<Integer> {
	SIM(1, "Sim"), 
	NAO(2, "Não");;

	private String descricao;

	private Integer codigo;

	private IndExcluidoEnum(Integer codigo, String descricao) {
		this.codigo = codigo;
		this.descricao = descricao;
	}

	public static IndExcluidoEnum get(Integer codigo) throws Exception {
		if (codigo != null) {
			for (IndExcluidoEnum obj : IndExcluidoEnum.values()) {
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

	public static Optional<IndExcluidoEnum> obter(final Number codigo) {
		return Optional.of(EnumAttributeUtil.fromCodigoAnyNumber(IndExcluidoEnum.class, codigo));
	}

}