package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.ContasPagar;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.repository.ContasPagarRepository;

@Service
public class ContasPagarService {
	@Autowired
	ContasPagarRepository contasPagarRepository;
	
	public List<ContasPagar> findAll() {
		return contasPagarRepository.listaContasPagarAtivo(IndExcluidoEnum.NAO);
	}

	public ContasPagar findById(Long id) {
		Optional<ContasPagar> obj = contasPagarRepository.findById(id);
		return obj.get();
	}

	public ContasPagar novo(ContasPagar contasPagar) {
		return contasPagarRepository.save(contasPagar);
	}

	public ContasPagar update(ContasPagar contasPagar, Long nroIntContasPagar) {
		contasPagar.setNroIntContasPagar(nroIntContasPagar);
		return contasPagarRepository.save(contasPagar);
	}

	public void delete(Long id) {
		Optional<ContasPagar> obj = contasPagarRepository.findById(id);
		obj.get().setIndExcluido(IndExcluidoEnum.SIM);
		contasPagarRepository.save(obj.get());
	}

}
