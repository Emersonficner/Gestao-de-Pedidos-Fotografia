package br.com.gestao.fotografia.controller;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.gestao.fotografia.DTO.PedidoDTO;
import br.com.gestao.fotografia.entity.Pedido;
import br.com.gestao.fotografia.service.PedidoService;

@RestController
@RequestMapping(value = "/pedido")
public class PedidoController {

	@Autowired
	private PedidoService pedidoService;

	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<List<PedidoDTO>> findAll() {
	    List<PedidoDTO> list = pedidoService.findAll().stream().map(PedidoDTO::new).collect(Collectors.toList());
	    return ResponseEntity.ok(list);
	}


	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		Pedido pedido = pedidoService.findById(id);
	    PedidoDTO pedidoDTO = new PedidoDTO(pedido);
	    return ResponseEntity.ok().body(pedidoDTO);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<Pedido> novo(@RequestBody Pedido pedido) {
		pedido = pedidoService.novo(pedido);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
				.buildAndExpand(pedido.getNroIntPedido()).toUri();
		return ResponseEntity.created(uri).body(pedido);
	}

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Pedido> update(@RequestBody Pedido pedido, @PathVariable Long id) {
		pedido = pedidoService.update(pedido, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin(origins = "*")
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		pedidoService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
