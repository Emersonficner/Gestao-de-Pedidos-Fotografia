package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.FormaPagamentoEnum;
import jakarta.persistence.Converter;

@Converter
public class FormaPagamentoEnumConverter extends AbstractEnumAttributeConverter<FormaPagamentoEnum, Integer> {

	  public FormaPagamentoEnumConverter() {
	      super(FormaPagamentoEnum.class);
	  }
	  
}
