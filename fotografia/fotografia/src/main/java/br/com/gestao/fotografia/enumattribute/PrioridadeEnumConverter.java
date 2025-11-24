package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.PrioridadeEnum;
import jakarta.persistence.Converter;

@Converter
public class PrioridadeEnumConverter extends AbstractEnumAttributeConverter< PrioridadeEnum, Integer> {

	  public PrioridadeEnumConverter() {
	      super(PrioridadeEnum.class);
	  }
	  
}
