package br.com.gestao.fotografia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.gestao.fotografia.entity.Pedido;
import br.com.gestao.fotografia.enums.IndExcluidoEnum;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
	
	@Query("select p from Cliente p where p.indExcluido in (:nao) ORDER BY id DESC")
	List<Pedido> listaPedidoAtivo(@Param("nao")IndExcluidoEnum nao);

}
