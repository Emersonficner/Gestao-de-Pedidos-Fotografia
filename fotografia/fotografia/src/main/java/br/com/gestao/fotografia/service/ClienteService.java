package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.Cliente;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.repository.ClienteRepository;

@Service
public class ClienteService {
	@Autowired
	ClienteRepository clienteRepository;

	public List<Cliente> findAll() {
		return clienteRepository.listaClienteAtivo(IndExcluidoEnum.NAO);
	}

	public Cliente findById(Long id) {
		Optional<Cliente> obj = clienteRepository.findById(id);
		return obj.get();
	}

	public Cliente novo(Cliente cliente) {
		cliente.setIndExcluido(IndExcluidoEnum.NAO);
		return clienteRepository.save(cliente);
	}

	public Cliente update(Cliente cliente, Long nroIntCliente) {
		cliente.setNroIntCliente(nroIntCliente);
		cliente.setIndExcluido(IndExcluidoEnum.NAO);
		return clienteRepository.save(cliente);
	}

	public void delete(Long nroIntCliente) {
		Optional<Cliente> obj = clienteRepository.findById(nroIntCliente);
		obj.get().setIndExcluido(IndExcluidoEnum.SIM);
		clienteRepository.save(obj.get());
	}

}
