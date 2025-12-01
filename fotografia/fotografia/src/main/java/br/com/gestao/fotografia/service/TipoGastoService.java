package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.TipoGasto;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.repository.TipoGastoRepository;

@Service
public class TipoGastoService {
	@Autowired
	TipoGastoRepository tipoGastoRepository;

	
	public List<TipoGasto> findAll() {
		return tipoGastoRepository.listaTipoGastoAtivo(IndExcluidoEnum.NAO);
	}

	public TipoGasto findById(Long id) {
		Optional<TipoGasto> obj = tipoGastoRepository.findById(id);
		return obj.get();
	}

	public TipoGasto novo(TipoGasto tipoGasto) {
		return tipoGastoRepository.save(tipoGasto);
	}

	public TipoGasto update(TipoGasto tipoGasto, Long nroIntTipoGasto) {
		tipoGasto.setNroIntTipoGasto(nroIntTipoGasto);
		return tipoGastoRepository.save(tipoGasto);
	}

	public void delete(Long id) {
		Optional<TipoGasto> obj = tipoGastoRepository.findById(id);
		obj.get().setIndExcluido(IndExcluidoEnum.SIM);
		tipoGastoRepository.save(obj.get());
	}

}
