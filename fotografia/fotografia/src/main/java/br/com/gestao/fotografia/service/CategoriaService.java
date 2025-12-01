package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.Categoria;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.repository.CategoriaRepository;

@Service
public class CategoriaService {
	@Autowired
	CategoriaRepository categoriaRepository;
	
	public List<Categoria> findAll() {
		return categoriaRepository.listaCategoriaAtivo(IndExcluidoEnum.NAO);
	}

	public Categoria findById(Long id) {
		Optional<Categoria> obj = categoriaRepository.findById(id);
		return obj.get();
	}

	public Categoria novo(Categoria categoria) {
		return categoriaRepository.save(categoria);
	}

	public Categoria update(Categoria categoria, Long nroIntCategoria) {
		categoria.setNroIntCategoria(nroIntCategoria);
		return categoriaRepository.save(categoria);
	}

	public void delete(Long id) {
		Optional<Categoria> obj = categoriaRepository.findById(id);
		obj.get().setIndExcluido(IndExcluidoEnum.SIM);
		categoriaRepository.save(obj.get());
	}

}
