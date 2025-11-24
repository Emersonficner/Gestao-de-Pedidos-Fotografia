package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.Categoria;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
	
	@Query("select c from Categoria c where c.indExcluido in (:nao) ORDER BY id DESC")
	List<Categoria> listaCategoriaAtivo(@Param("nao")IndExcluidoEnum nao);

}
