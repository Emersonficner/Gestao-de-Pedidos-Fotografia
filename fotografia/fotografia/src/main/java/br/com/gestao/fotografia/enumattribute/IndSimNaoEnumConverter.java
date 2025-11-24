package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.IndSimNaoEnum;
import jakarta.persistence.Converter;

@Converter
public class IndSimNaoEnumConverter extends AbstractEnumAttributeConverter<IndSimNaoEnum, String> {

	  public IndSimNaoEnumConverter() {
	      super(IndSimNaoEnum.class);
	  }
}
