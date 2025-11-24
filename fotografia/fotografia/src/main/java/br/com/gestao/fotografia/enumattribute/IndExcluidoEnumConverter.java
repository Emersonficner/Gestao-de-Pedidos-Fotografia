package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import jakarta.persistence.Converter;

@Converter
public class IndExcluidoEnumConverter extends AbstractEnumAttributeConverter< IndExcluidoEnum, Integer> {

	  public IndExcluidoEnumConverter() {
	      super(IndExcluidoEnum.class);
	  }
}
