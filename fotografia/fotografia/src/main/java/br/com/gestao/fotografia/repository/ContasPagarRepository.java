package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.ContasPagar;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface ContasPagarRepository extends JpaRepository<ContasPagar, Long> {
	
	@Query("SELECT c FROM ContasPagar c "
	        + "WHERE c.indExcluido = :nao "
	        + "ORDER BY c.nroIntContasPagar DESC")
	List<ContasPagar> listaContasPagarAtivo(@Param("nao")IndExcluidoEnum nao);

}
  