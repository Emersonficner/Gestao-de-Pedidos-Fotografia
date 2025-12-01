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

import br.com.gestao.fotografia.entity.ContasPagar;
import br.com.gestao.fotografia.service.ContasPagarService;

@RestController
@RequestMapping(value = "/contas")
public class ContasPagarController {

	@Autowired
	private ContasPagarService contasPagarService;
	
	@CrossOrigin(origins = "*")
	@GetMapping
	public ResponseEntity<List<ContasPagar>> findAll() {
		List<ContasPagar> list = contasPagarService.findAll();
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable Long id) {
		ContasPagar list = contasPagarService.findById(id);
		return ResponseEntity.ok().body(list);
	}

	@CrossOrigin(origins = "*")
	@PostMapping
	public ResponseEntity<ContasPagar> novo(@RequestBody ContasPagar contasPagar) {
		contasPagar = contasPagarService.novo(contasPagar);
		URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
				.buildAndExpand(contasPagar.getNroIntContasPagar()).toUri();
		return ResponseEntity.created(uri).body(contasPagar);
	}

	@CrossOrigin
	@RequestMapping(value = "/{id}", method = RequestMethod.PUT)
	public ResponseEntity<ContasPagar> update(@RequestBody ContasPagar contasPagar, @PathVariable Long id) {
		contasPagar = contasPagarService.update(contasPagar, id);
		return ResponseEntity.noContent().build();
	}

	@CrossOrigin
	@DeleteMapping(value = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable Long id) {
		contasPagarService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
