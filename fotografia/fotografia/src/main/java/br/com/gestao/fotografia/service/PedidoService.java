package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.Pedido;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.repository.PedidoRepository;

@Service
public class PedidoService {
	@Autowired
	PedidoRepository pedidoRepository;

	public List<Pedido> findAll() {
		return pedidoRepository.listaPedidoAtivo(IndExcluidoEnum.NAO);
	}

	public Pedido findById(Long id) {
		Optional<Pedido> obj = pedidoRepository.findById(id);
		return obj.get();
	}

	public Pedido novo(Pedido pedido) {
		return pedidoRepository.save(pedido);
	}

	public Pedido update(Pedido pedido, Long id) {
		pedido.setNroIntPedido(id);
		return pedidoRepository.save(pedido);
	}

	public void delete(Long id) {
		Optional<Pedido> obj = pedidoRepository.findById(id);
		obj.get().setIndExcluido(IndExcluidoEnum.NAO);
		pedidoRepository.save(obj.get());
	}

}
