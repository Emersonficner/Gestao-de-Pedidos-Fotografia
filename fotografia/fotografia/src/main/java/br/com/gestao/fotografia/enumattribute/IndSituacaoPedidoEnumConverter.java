package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.IndSituacaoPedidoEnum;
import jakarta.persistence.Converter;

@Converter
public class IndSituacaoPedidoEnumConverter extends AbstractEnumAttributeConverter< IndSituacaoPedidoEnum, Integer> {

	  public IndSituacaoPedidoEnumConverter() {
	      super(IndSituacaoPedidoEnum.class);
	  }
	  
}
