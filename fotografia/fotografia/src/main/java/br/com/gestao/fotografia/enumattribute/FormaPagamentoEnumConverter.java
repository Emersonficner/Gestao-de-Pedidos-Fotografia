package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.EtapaPedidoEnum;
import jakarta.persistence.Converter;

@Converter
public class FormaPagamentoEnumConverter extends AbstractEnumAttributeConverter< EtapaPedidoEnum, Integer> {

	  public FormaPagamentoEnumConverter() {
	      super(EtapaPedidoEnum.class);
	  }
	  
}
