package mx.gob.tabasco.sa.anuencia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UsuarioFirmanteDto;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioFirmante;
import mx.gob.tabasco.sa.anuencia.service.impl.UsuarioFirmanteServiceImpl;

@RestController
@RequestMapping("/api/usuarioFirmante")
public class UsuarioFirmanteResource {
	
	@Autowired
	UsuarioFirmanteServiceImpl usuarioFirmanteServiceImpl;

	@GetMapping()
	public List<UsuarioFirmanteDto> list() {
		return usuarioFirmanteServiceImpl.list();
    }

	
	@GetMapping("/findByUsuario")
	public UsuarioFirmanteDto getUsuario(@RequestParam(required = true, name = "usuario") String usuario,
			@RequestParam(required = true, name = "numCertificado") String numCertificado,
			@RequestParam(required = true, name = "tipoFirmante") String tipoFirmante) {
		return usuarioFirmanteServiceImpl.getUsuarioFirmante(usuario, numCertificado, tipoFirmante);
	}
	
	
	@GetMapping("/findAll")
	public List<UsuarioFirmanteDto> getUsuariosFirmantes() {
		return usuarioFirmanteServiceImpl.obtenerUsuariosFirmantes();
	}
	
	@GetMapping("/findById/{id}")
	public UsuarioFirmanteDto getUsuarioFirmante(@PathVariable("id") long id) {
		return usuarioFirmanteServiceImpl.obtenerUsuarioFirmante(id);
	}
	
	@PostMapping("/save")
	public UsuarioFirmanteDto guardarUsuarioFirmante(@RequestBody UsuarioFirmanteDto usuarioFirmanteDto) {
		return usuarioFirmanteServiceImpl.guardarUsuarioFirmante(usuarioFirmanteDto);
	}
	
	@PutMapping("/update")
	public UsuarioFirmanteDto actualizarUsuarioFirmante(@RequestBody UsuarioFirmanteDto usuarioFirmanteDto) {
		return usuarioFirmanteServiceImpl.actualizarUsuarioFirmante(usuarioFirmanteDto);
	}
	
	@PutMapping("/{id_firmante}/status")
	public UsuarioFirmanteDto actualizarEstatusFirmante(@PathVariable("id_firmante") long id, 
		@RequestBody UsuarioFirmanteDto usuarioFirmanteDto, 
		@RequestParam(required = false, name = "estado") Boolean estatus_nuevo) {
		//System.out.println("Usuario: " + usuarioFirmanteDto.getUsuario());
		//System.out.println("Firma: " + usuarioFirmanteDto.getCatalogoTipoFirma());
		return usuarioFirmanteServiceImpl.activarDesactivarFirmante(usuarioFirmanteDto, id, estatus_nuevo);
	}
}
