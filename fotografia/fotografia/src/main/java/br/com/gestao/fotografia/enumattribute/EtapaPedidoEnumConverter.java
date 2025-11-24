package br.com.gestao.fotografia.enumattribute;

import br.com.gestao.fotografia.enums.EtapaPedidoEnum;
import jakarta.persistence.Converter;

@Converter
public class EtapaPedidoEnumConverter extends AbstractEnumAttributeConverter< EtapaPedidoEnum, Integer> {

	  public EtapaPedidoEnumConverter() {
	      super(EtapaPedidoEnum.class);
	  }
	  
}
