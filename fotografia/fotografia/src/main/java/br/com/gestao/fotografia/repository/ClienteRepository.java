package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.Cliente;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
	
	@Query("select c from Cliente c where c.indExcluido in (:nao) ORDER BY id DESC")
	List<Cliente> listaClienteAtivo(@Param("nao")IndExcluidoEnum nao);

}
