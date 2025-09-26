package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioConCopiaDto;
import mx.gob.tabasco.sa.anuencia.service.impl.UsuarioConCopiaServiceImpl;

@RestController
@RequestMapping("/api/usuarioConCopia")
public class UsuarioConCopiaResource {
	@Autowired
	UsuarioConCopiaServiceImpl usuarioConCopiaServiceImpl;

	@PostMapping
	public UsuarioConCopiaDto guardar(@RequestBody UsuarioConCopiaDto usuarioConCopiaDto) {
		return usuarioConCopiaServiceImpl.guardar(usuarioConCopiaDto);
	}

	@GetMapping("/lista/{usuario}")
	public List<UsuarioConCopiaDto> list(@PathVariable("usuario") String usuario) {
		return usuarioConCopiaServiceImpl.listaByUsuario(usuario);
	}
	
	@DeleteMapping("/{idUsuarioCC}")
	public void eliminarAnuenciaLote(@PathVariable("idUsuarioCC") long idUsuarioCC) {

		usuarioConCopiaServiceImpl.eliminar(idUsuarioCC);
	}
}
