package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.Produto;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;
import br.com.gestao.fotografia.repository.ProdutoRepository;

@Service
public class ProdutoService {
	@Autowired
	ProdutoRepository produtoRepository;

	public List<Produto> findAll() {
		return produtoRepository.listaProdutoAtivo(IndExcluidoEnum.NAO);
	}

	public Produto findById(Long id) {
		Optional<Produto> obj = produtoRepository.findById(id);
		return obj.get();
	}

	public Produto novo(Produto produto) {
		return produtoRepository.save(produto);
	}

	public Produto update(Produto produto, Long nroIntIProduto) {
		produto.setNroIntIProduto(nroIntIProduto);;
		return produtoRepository.save(produto);
	}

	public void delete(Long nroIntIProduto) {
		Optional<Produto> obj = produtoRepository.findById(nroIntIProduto);
		obj.get().setIndExcluido(IndExcluidoEnum.SIM);
		produtoRepository.save(obj.get());
	}

}
