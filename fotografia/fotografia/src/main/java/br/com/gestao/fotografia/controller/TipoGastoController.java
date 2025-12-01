package br.com.gestao.fotografia.controller;

import java.net.URI;
import java.util.List;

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

import br.com.gestao.fotografia.entity.TipoGasto;
import br.com.gestao.fotografia.service.TipoGastoService;

@RestController
@RequestMapping(value = "/tipo/gasto")
public class TipoGastoController {

	@Autowired
	private TipoGastoService tipoGastoService;
	
	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<List<TipoGasto>> findAll() {
		List<TipoGasto> list = tipoGastoService.findAll();
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		TipoGasto list = tipoGastoService.findById(id);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<TipoGasto> novo(@RequestBody TipoGasto tipoGasto) {
		tipoGasto = tipoGastoService.novo(tipoGasto);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
				.buildAndExpand(tipoGasto.getNroIntTipoGasto()).toUri();
		return ResponseEntity.created(uri).body(tipoGasto);
	}

	@CrossOrigin
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<TipoGasto> update(@RequestBody TipoGasto tipoGasto, @PathVariable Long id) {
		tipoGasto = tipoGastoService.update(tipoGasto, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		tipoGastoService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
