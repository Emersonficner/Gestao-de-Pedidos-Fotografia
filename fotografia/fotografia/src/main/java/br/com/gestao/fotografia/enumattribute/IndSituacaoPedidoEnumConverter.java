package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.EtapaPedidoEnum;
import jakarta.persistence.Converter;

@Converter
public class IndSituacaoPedidoEnumConverter extends AbstractEnumAttributeConverter< EtapaPedidoEnum, Integer> {

	  public IndSituacaoPedidoEnumConverter() {
	      super(EtapaPedidoEnum.class);
	  }
	  
}
