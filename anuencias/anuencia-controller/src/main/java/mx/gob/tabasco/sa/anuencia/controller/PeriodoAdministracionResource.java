package mx.gob.tabasco.sa.anuencia.controller;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;														  
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PeriodoAdministracionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.UserDto;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaHome;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaLoteServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.CatalogoImagenesServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.PeriodoAdministracionServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ReporteServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.SubCategoriaServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.UsuarioServiceImpl;
import net.sf.jasperreports.engine.JRException;

@RestController
@RequestMapping("/periodoAdministracion")
public class PeriodoAdministracionResource {
	
	@Autowired
	PeriodoAdministracionServiceImpl periodoAdministracionServiceImpl;
	
	@Autowired
	CatalogoImagenesServiceImpl catalogoImagenesServiceImpl;
	
	@Autowired
	AnuenciaServiceImpl anuenciaServiceImpl;
	
	@Autowired
	AnuenciaLoteServiceImpl anuenciaLoteServiceImpl;
	
	@Autowired
	ReporteServiceImpl reporteServiceImpl;
	
	@Autowired
	SubCategoriaServiceImpl subCategoriaServiceImpl;
	
	@Autowired
	UsuarioServiceImpl usuarioService;
	
	@GetMapping("/{id_periodo_admin}")
	public PeriodoAdministracionDto getPeriodoAdminById(@PathVariable("id_periodo_admin") long id_periodo_admin) {
		return periodoAdministracionServiceImpl.getPeriodoAdministracionById(id_periodo_admin);
	}
	
	@GetMapping("/obtenerPeriodo")
	public PeriodoAdministracionDto getPeriodoAdminByActivo() throws Exception {
		return periodoAdministracionServiceImpl.getPeriodoAdministracionByActivo();
	}
	
	@GetMapping("/consultaByHash")
	public AnuenciaDto obtenerAnuenciaByHash(@RequestParam("id_anuencia") String id_anuencia) {
		return anuenciaServiceImpl.getAnuenciaByHash(id_anuencia);
	}
	
	@GetMapping("/listaDetalle/{id_anuencia}")
	public List<AnuenciaLoteDto> getAnuenciaLotesByAnuencia(@PathVariable("id_anuencia") long id_anuencia) {
		return anuenciaLoteServiceImpl.getLotesByIdAnuencia(id_anuencia);
	}
	
	@GetMapping(value = "pdf/{id_anuencia}", produces = "application/json")
	public Map<String, String> getReporte(@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam(required = false, name = "modulo") String modulo,
			@RequestParam(required = true, name = "esDetallado") String esDetallado) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {		
		return reporteServiceImpl.getReporte(id_anuencia, null,esDetallado, false);
	}
	
	@GetMapping(value = "oficio/{id_anuencia}", produces = "application/json")
	public Map<String, String> getReporte(@PathVariable("id_anuencia") long id_anuencia) throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException, IOException {		
		  return reporteServiceImpl.getReporteOficios(id_anuencia,null, false);
	}
	
	@GetMapping("/descargarSubCategoriaDoc/{id_Documento}")
	public Map<String, String> descargarSubCategoriaDoc(@PathVariable("id_Documento") Long id_documento) throws IOException {
		Map<String, String> archivodescarga = new HashMap<String, String>();
		SubCategoriaDocumento subCategoriaDocumento = subCategoriaServiceImpl.getSubCategoriaDocumentoById(id_documento);

		archivodescarga.put("fileName", subCategoriaDocumento.getDescripcion());
		archivodescarga.put("file", Base64.getEncoder()
				.encodeToString(Files.readAllBytes(
						Paths.get(subCategoriaDocumento.getRuta()).toAbsolutePath())));

		return archivodescarga;
	}
	
	@GetMapping("visualizar/img/{nombreFoto:.+}")
	public ResponseEntity<Resource> verArchivo (@PathVariable String nombreFoto){
		
		//AnuenciaDocumento anuenciaDocumento= anuenciaDocumentoServiceImpl.getAnuenciaDocumentoById(id_documento);
		
		Resource recurso = null;
		
		Path rutaArchivo = Paths.get(AnuenciaHome.pathImagen).resolve(nombreFoto).toAbsolutePath();
		
		try {
			recurso = new UrlResource(rutaArchivo.toUri());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		if(recurso.exists() && !recurso.isReadable()) {
			throw new RuntimeException("Error no se pudo cargar l archivo");
		}else {
			HttpHeaders cabecera = new HttpHeaders();
			cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");
			
			return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
		}
		
	}
	
	@GetMapping("catalogoImagen/ver/{idImagen}")
	public ResponseEntity<Resource> verImagen (@PathVariable Long idImagen){		
		return catalogoImagenesServiceImpl.verCatalogoImagenesById(idImagen);		
	}
	
	//resetear contrasenia -  busca por id_usuario
	@PutMapping("resetearContrasena/{id_usuario}")
	public UserDto actualizarContrasena(@PathVariable("id_usuario") long id_usuario,
			@RequestParam(required = false, name = "contrasena_nueva") String contrase_nueva) {
		return usuarioService.actualizarContrasena(id_usuario, contrase_nueva);
	}
	
	@GetMapping("/searchByUsuario")
	public UserDto searchByUsuario(
			@RequestParam(required = false, name = "usuario") String usuario) {
		return usuarioService.buscarUsuario(usuario);
	}
}
