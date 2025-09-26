package mx.gob.tabasco.sa.anuencia.controller;

import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_ELIMINAR;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.CON_OBSERVACIONES;
import static mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento.ENTIDAD_SUBCATEGORIA_DOCUMENTO;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaDocumentoServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaHome;
import mx.gob.tabasco.sa.anuencia.service.impl.ObservacionServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.SubCategoriaServiceImpl;

@Controller
@RestController
@RequestMapping("/api/anuenciaDocumento")
public class AnuenciaDocumentoResource {

	@Autowired
	AnuenciaDocumentoServiceImpl anuenciaDocumentoServiceImpl;

	@Autowired
	ObservacionServiceImpl observacion;

	@Autowired
	SubCategoriaServiceImpl subCategoriaDocumentoServiceImpl;

	@GetMapping("/{id_anuencia}")
	public List<AnuenciaDocumentoDto> obtenerAnuencia(@PathVariable("id_anuencia") long id_anuencia) {
		return anuenciaDocumentoServiceImpl.getAnuenciasDocumentos(id_anuencia);
	}

	@GetMapping("/listDocRequerido/{id_anuencia}")
	public List<AnuenciaDocumentorequeridoDto> obtenerAnuenciaDocumentos(
			@PathVariable("id_anuencia") long id_anuencia,
			@RequestParam(required = false, name = "tipo") String tipo) {
		return anuenciaDocumentoServiceImpl.getAnuenciasDocumentosRequeridos(id_anuencia,tipo);
	}

	@PostMapping("/subirArchivo")
	public ResponseEntity<?> subirArchivo(@RequestParam(required = false, name = "archivo") MultipartFile archivo,
			@RequestParam("id_anuencia") Long id_anuencia, @RequestParam("id_docRequerido") Long id_docRequerido,
			@RequestParam(required = false, name = "id_documento") Long id_documento,
			@RequestPart("observacion") String anuenciaObservacionDto,
			@RequestParam(required = false, name = "proveedor") Long proveedor,
			@RequestParam("nombreDocumento") String nombreDocumento,
			@RequestParam("fechaDocumento") Date fechaDocumento,
			@RequestParam(required = false, name = "usuario") String usuario) throws Exception {
		
		return anuenciaDocumentoServiceImpl.guardarArchivo(archivo, id_anuencia, id_docRequerido, id_documento, anuenciaObservacionDto, proveedor, nombreDocumento,
		fechaDocumento, usuario, null, null, null, null );
	}

	@PutMapping("/actualizarHashDocumento/{id_documento}")
	public AnuenciaDocumentoDto actualizaHashDocumento(@PathVariable("id_documento") Long id_documento, 
			 @RequestBody AnuenciaDocumentoDto documentoDto ) {
		return anuenciaDocumentoServiceImpl.actualizaHashDocumento(id_documento, documentoDto);
	}
	
	@DeleteMapping("/eliminarArchivo/{id_documento}")
	public ResponseEntity<?> eliminarArchivo(@PathVariable("id_documento") Long id_documento,
			@RequestParam("usuario") String usuarioSesion, @RequestParam("id_observacion") String id_observacion,
			@RequestParam("columna") String columna) throws Exception {
		Map<String, Object> response = new HashMap<>();
		// String rutaFisica = "C://ANUENCIAFILE";
		String rutaFisica = AnuenciaHome.pathFileDocumentos;

		AnuenciaDocumento anuenciaDocumento = anuenciaDocumentoServiceImpl.getAnuenciaDocumentoById(id_documento);

		if (anuenciaDocumento != null) {

			String nombreArchivoUsuario = anuenciaDocumento.getNombreDocumento();

			String nombreArchivop1 = nombreArchivoUsuario.replaceAll("[^\\dA-Za-z]", "");
			String nombreArchivop2 = nombreArchivop1.replaceAll("[\\W]|_", "");
			String nombreArchivo = nombreArchivop2.replaceAll("[^a-zA-Z0-9]", "");

			String nombreArchivoDelete = nombreArchivo;

			if (nombreArchivoDelete != null && nombreArchivoDelete.length() > 0) {
				Path rutaArchivo = Paths.get(anuenciaDocumento.getRutaDocumento()).toAbsolutePath();
				File archivo = rutaArchivo.toFile();
				if (archivo.exists() && archivo.canRead()) {
					archivo.delete();
				}
			}

			if (anuenciaDocumento.getAnuencia().getEstatusAnuencia().getCodigo().equals(CON_OBSERVACIONES)) {
				Long idObservacion = null;
				if (id_observacion != null && id_observacion != "") {
					idObservacion = new Long(id_observacion);
				}

				this.observacion.updateAnuenciaDocumentoSolventa(null, anuenciaDocumento, EVENTO_ELIMINAR,
						usuarioSesion, idObservacion, columna);
			} else {
				anuenciaDocumentoServiceImpl.eliminarAnuenciaDocumento(anuenciaDocumento.getId());
			}

			response.put("mensaje", "El Archivo se Elimino correctamente.");

			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
		}

		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}

	@GetMapping("/download/{id_Documento}")
	public Map<String, String> dowloadFile(@PathVariable("id_Documento") Long id_documento) throws IOException {
		Map<String, String> fileDowload = new HashMap<String, String>();
		AnuenciaDocumento anuenciaDocumento = anuenciaDocumentoServiceImpl.getAnuenciaDocumentoById(id_documento);

		fileDowload.put("fileName", anuenciaDocumento.getDescripcionDocumento());
		fileDowload.put("file", Base64.getEncoder().encodeToString(Files.readAllBytes(Paths
				.get(AnuenciaHome.pathFileDocumentos).resolve(anuenciaDocumento.getRutaDocumento()).toAbsolutePath())));

		return fileDowload;
	}

	@GetMapping("/getById/{id_Documento}")
	public AnuenciaDocumentoDto getDocumento(@PathVariable("id_Documento") Long id_documento) {
		return anuenciaDocumentoServiceImpl.getById(id_documento);
	}

	@PostMapping("/validarArchivo")
	public Map<String, Object> validarArchivo(@RequestParam(required = false, name = "archivo") MultipartFile archivo,
			@RequestParam("id_anuencia") Long id_anuencia, @RequestParam("id_docRequerido") Long id_docRequerido,
			@RequestParam(required = false, name = "id_documento") Long id_documento,
			@RequestParam("nombreDocumento") String nombreDocumento,
			@RequestParam(required = false, name = "modulo") String modulo) throws Exception {

		// Declaracion de variables
		Map<String, Object> response = new HashMap<>();
		Path rutaArchivoAnterior = null;

		if (archivo != null && !archivo.isEmpty()) {
			Boolean iguales = Boolean.TRUE;

			if (modulo != null && modulo.equals(ENTIDAD_SUBCATEGORIA_DOCUMENTO)) {
				SubCategoriaDocumento subCategoriaDocumento = this.subCategoriaDocumentoServiceImpl
						.getSubCategoriaDocumentoById(id_documento);

				rutaArchivoAnterior = Paths.get(AnuenciaHome.pathFileDocumentos)
						.resolve(subCategoriaDocumento.getRuta()).toAbsolutePath();
			} else {
				AnuenciaDocumento docArchivo = anuenciaDocumentoServiceImpl.getAnuenciaDocumentoById(id_documento);

				rutaArchivoAnterior = Paths.get(AnuenciaHome.pathFileDocumentos).resolve(docArchivo.getRutaDocumento())
						.toAbsolutePath();
			}

			File archivoAnterior = rutaArchivoAnterior.toFile();

			BufferedReader fileNew = new BufferedReader(new InputStreamReader(archivo.getInputStream()));
			BufferedReader fileBack = new BufferedReader(new FileReader(archivoAnterior));

			String sCadena1 = fileNew.readLine();
			String sCadena2 = fileBack.readLine();

			while ((sCadena1 != null) && (sCadena2 != null) && iguales) {
				if (!sCadena1.equals(sCadena2))
					iguales = false;
				sCadena1 = fileNew.readLine();
				sCadena2 = fileBack.readLine();
			}

			if ((iguales) && (sCadena1 == null) && (sCadena2 == null)) {
				throw new RuntimeException(
						"No se encontraron cambios al archivo para solventar la observacion revise por favor.");
			}

		}

		response.put("validar", "VALIDADO");

		return response;
	}
}
