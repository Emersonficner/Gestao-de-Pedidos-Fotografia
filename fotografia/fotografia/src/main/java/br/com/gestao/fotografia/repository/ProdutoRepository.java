package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.Produto;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	
	@Query("select p from Produto p where p.indExcluido in (:nao) ORDER BY id DESC")
	List<Produto> listaProdutoAtivo(@Param("nao")IndExcluidoEnum nao);

}
