package br.com.gestao.fotografia.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.gestao.fotografia.entity.Usuario;
import br.com.gestao.fotografia.enums.IndSimNaoEnum;
import br.com.gestao.fotografia.repository.UsuarioRepository;


@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

//	@Autowired
//	private PasswordEncoder passwordEncoder;

//	private String senhaComHash;

	public List<Usuario> findAll() {
		return usuarioRepository.listaUsuarioAtivo(IndSimNaoEnum.NAO);
	}

	public Usuario findById(Long id) {
		Optional<Usuario> obj = usuarioRepository.findById(id);
		return obj.get();
	}

/*	public List<Usuario> usuarioManutendor(List<GrupoUsuario> list, Usuario usuario) {
		List<Grupo> listGrupos = new LinkedList<>();
		for (GrupoUsuario grupoUsuario : list) {
			listGrupos.add(grupoUsuario.getGrupo());
		}
		return usuarioRepository.listaSolicitacoesPorGrupos(usuario, IndSimNaoEnum.NAO);
	}
*/
	public Usuario findByUsuario(String string) {
		Optional<Usuario> obj = Optional.ofNullable(usuarioRepository.findByUsuario(string));
		return obj.get();
	}

/*	public Usuario novo(Usuario usuario) {
		usuario.setIndExcluido(IndSimNaoEnum.NAO);
		this.senhaComHash = passwordEncoder.encode(usuario.getSenha());
		usuario.setSenha(this.senhaComHash);
		return usuarioRepository.save(usuario);
	}

	public Usuario update(Usuario usuario, Long id) {
		this.senhaComHash = passwordEncoder.encode(usuario.getSenha());
		usuario.setSenha(this.senhaComHash);
		usuario.setIndExcluido(IndSimNaoEnum.NAO);
		usuario.setNroIntUsuario(id);
		return usuarioRepository.save(usuario);
	}
*/
	public void delete(Long id) {
		Optional<Usuario> obj = usuarioRepository.findById(id);
		obj.get().setIndExcluido(IndSimNaoEnum.SIM);
		usuarioRepository.save(obj.get());
	}
}
