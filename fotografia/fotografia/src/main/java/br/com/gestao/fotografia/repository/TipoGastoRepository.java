package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.TipoGasto;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface TipoGastoRepository extends JpaRepository<TipoGasto, Long> {
	
	@Query("select t from TipoGasto t where t.indExcluido in (:nao) ORDER BY id DESC")
	List<TipoGasto> listaTipoGastoAtivo(@Param("nao")IndExcluidoEnum nao);

}
