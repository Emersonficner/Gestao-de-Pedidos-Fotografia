package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.Categoria;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
	
	 @Query("SELECT c FROM Categoria c "
	         + "WHERE c.indExcluido = :nao "
	         + "ORDER BY c.nroIntCategoria DESC")
	    List<Categoria> listaCategoriaAtivo(@Param("nao") IndExcluidoEnum nao);

}

