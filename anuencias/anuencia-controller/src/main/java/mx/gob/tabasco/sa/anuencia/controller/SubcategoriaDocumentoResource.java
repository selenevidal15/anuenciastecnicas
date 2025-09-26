package mx.gob.tabasco.sa.anuencia.controller;

import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_ELIMINAR;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.CON_OBSERVACIONES;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import com.fasterxml.jackson.databind.ObjectMapper;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaHome;
import mx.gob.tabasco.sa.anuencia.service.impl.AnuenciaLoteServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.ObservacionServiceImpl;
import mx.gob.tabasco.sa.anuencia.service.impl.SubCategoriaServiceImpl;
import mx.gob.tabasco.sa.anuencia.utilerias.GeneradorHash;

@RestController
@RequestMapping("/api/subCategoriaDocumento")
public class SubcategoriaDocumentoResource {

	@Autowired
	AnuenciaLoteServiceImpl anuenciaLoteServiceImpl;

	@Autowired
	SubCategoriaServiceImpl subCategoriaServiceImpl;

	@Autowired
	ObservacionServiceImpl observacion;
	
	@Autowired
	private SubCategoriaDocumentoRepository subCategoriaDocumentoRepository;
	
	private GeneradorHash generaHash = new GeneradorHash();

	@PostMapping("/subirDocumentoSubCategoria")
	public ResponseEntity<?> subirArchivo(@RequestParam(required = false, name="archivo") MultipartFile archivo, @RequestParam("id_lote") Long id_lote,
										  @RequestParam("id_docRequerido") Long id_docRequerido,
										  @RequestParam(required = false, name = "id_SubcategoriaDocumento") Long id_SubcategoriaDocumento,
									      @RequestPart("observacion") String anuenciaObservacionDto,
										  @RequestParam(required = false, name = "proveedor") Long proveedor,
										  @RequestParam("nombreDocumento") String nombreDocumento,
										  @RequestParam("fechaDocumento") Date fechaDocumento,
										  @RequestParam(required = false, name = "usuario") String usuario) throws Exception{

		//Declaracion de variables
		Map<String, Object> response = new HashMap<>();
		SubCategoriaDocumentoDto  subCategoriaDocumentoDto = new SubCategoriaDocumentoDto();
		AnuenciaObservacionDto observacion = new ObjectMapper().readValue(anuenciaObservacionDto,
				AnuenciaObservacionDto.class);
		
		String rutaFisica = null;
		String nombreArchivoUsuario = null;
		String nombreArchivo = null;
		String nombreArchivoCopia = null;
		String nombreArchivoUsuarioCopia = null;
		Path rutaArchivoCopia = null;
		String extension = null;
		int lastIndexOf = 0;
		Calendar fecha = Calendar.getInstance();
		Integer annio = fecha.get(Calendar.YEAR);

		CatProveedoresDto proveedorDto = new CatProveedoresDto();
		if (proveedor > 0) {
			proveedorDto.setId(proveedor);
		}

		AnuenciaLoteDto anuenciaLoteDto = anuenciaLoteServiceImpl.getById(id_lote);

		SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = subCategoriaServiceImpl.getSubCategoriaDocumentoRequeridoById(id_docRequerido);


		 rutaFisica = AnuenciaHome.pathFileDocumentos + annio + AnuenciaHome.separator + anuenciaLoteDto.getIdAnuencia() + AnuenciaHome.separator
				+ id_lote + AnuenciaHome.separator + subCategoriaDocumentoRequerido.getDocumento().getTipo().getId();

		  File directorio = new File(rutaFisica);
		  if (!directorio.exists()) {
	            if (directorio.mkdirs()) {
	                System.out.println("El directorio fue creado.");
	            } else {
	                System.out.println("Error al crear el directorio");
	            }
	        }

	//	AnuenciaDto anuenciaDto = anuenciaServiceImpl.getAnuenciaById(idAnuencia);										
		if(archivo != null && !archivo.isEmpty()) {
		    nombreArchivoUsuario = archivo.getOriginalFilename();
		    String hashCodeDocumento = GeneradorHash.obtenerHashByte(archivo.getBytes(), generaHash.SHA256);

			 //Calcula el tama�o de la extension
		     lastIndexOf = nombreArchivoUsuario.lastIndexOf(".");

		     //Se obtiene la extension
  		     extension =  nombreArchivoUsuario.substring(lastIndexOf);


			 nombreArchivo = nombreArchivoUsuario.replace(extension, "").replaceAll("[^\\dA-Za-z]", "").replaceAll("[\\W]|_", "")
					 .replaceAll("[^a-zA-Z0-9]", "") + extension;
			
			Path rutaArchivo = Paths.get(rutaFisica).resolve(nombreArchivo).toAbsolutePath();
			//m�todo para buscar el archivo anterior del cliente
			//SubCategoriaDocumento subCategoriaDocumento = subCategoriaServiceImpl.getSubCategoriaDocumentos(id_lote, id_docRequerido, nombreArchivo);
			// Objeto con observacion a solventar.

			//AnuenciaObservacionDto observacion = new ObjectMapper().readValue(anuenciaObservacionDto, AnuenciaObservacionDto.class);

			SubCategoriaDocumento subCategoriaDocumento = this.existeDocumento(anuenciaLoteDto, id_docRequerido, nombreArchivo);
			try {
				if(subCategoriaDocumento.getId() != null) {
					String nombreArchivoAnterior = subCategoriaDocumento.getDescripcion();

					if(nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
						 nombreArchivoCopia =  "1" + subCategoriaDocumento.getDescripcion();
						 //nombreArchivoUsuarioCopia = "1" + subCategoriaDocumento.getNombre();

						 rutaArchivoCopia = Paths.get(rutaFisica).resolve(nombreArchivoCopia).toAbsolutePath();

						//Path rutaArchivoAnterior = Paths.get(rutaFisica).resolve(nombreArchivoAnterior).toAbsolutePath();
						//File archivoAnterior = rutaArchivoAnterior.toFile();

						/*if(observacion != null && observacion.getId() != null) {
							Boolean iguales = Boolean.TRUE;


							BufferedReader fileNew = new BufferedReader(new InputStreamReader(archivo.getInputStream()));
							BufferedReader fileBack = new BufferedReader(new FileReader(archivoAnterior));

							String sCadena1 = fileNew.readLine();
							String sCadena2 = fileBack.readLine();

							while ((sCadena1!=null) && (sCadena2!=null) && iguales) {
								if (!sCadena1.equals(sCadena2))
									iguales = false;
								 sCadena1 = fileNew.readLine();
								 sCadena2 = fileBack.readLine();
							}

							if ((iguales) && (sCadena1==null) && (sCadena2==null)) {
								throw new RuntimeException("No se encontraron cambios al archivo para solventar la observaci�n revise por favor.");
							}
						}*/

						//if(archivoAnterior.exists() && archivoAnterior.canRead()) {
						//	archivoAnterior.delete();
							Files.copy(archivo.getInputStream(), rutaArchivoCopia);

							subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
							subCategoriaDocumentoDto.setDescripcion(nombreArchivoCopia);
							subCategoriaDocumentoDto.setRuta(rutaArchivoCopia.toString());
							subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
							subCategoriaDocumentoDto.setFecha(fechaDocumento);
							subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
							subCategoriaDocumentoDto.setNombre(nombreDocumento);
							subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);
							subCategoriaDocumentoDto.setHashDocumento(hashCodeDocumento);

							subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto,observacion,usuario);

							response.put("mensaje", "El Archivo se guardo correctamente");

							return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
						//}
					}else 	if(id_SubcategoriaDocumento > 0) {

						subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
						subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
						subCategoriaDocumentoDto.setDescripcion(nombreArchivoCopia);
						subCategoriaDocumentoDto.setRuta(rutaArchivoCopia != null ? rutaArchivoCopia.toString() : null);
						subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
						subCategoriaDocumentoDto.setFecha(fechaDocumento);
						subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
						subCategoriaDocumentoDto.setNombre(nombreDocumento);
						subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);
						subCategoriaDocumentoDto.setHashDocumento(hashCodeDocumento);

						subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto,observacion,usuario);

						response.put("mensaje", "El Archivo se actualizó correctamente");

						return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
					}

				} else {
					Files.copy(archivo.getInputStream(), rutaArchivo);
				}

			} catch (IOException e) {
				response.put("mensaje", "Error al subir el archivo"+e.getMessage());
				response.put("error", "Error al subir el archivo");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}

			if(subCategoriaDocumento.getId() != null) {
			//	String nombreArchivoUsuarioCopia = subCategoriaDocumento.getNombre() + "1";
			//	String nombreArchivoCopia = subCategoriaDocumento.getDescripcion() + "1";




				/*subCategoriaDocumentoDto.setId(subCategoriaDocumento.getId());
				subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
				subCategoriaDocumentoDto.setNombre(nombreArchivo);
				subCategoriaDocumentoDto.setRuta(rutaArchivo.toString());
				subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
				subCategoriaDocumentoDto.setDescripcion(subCategoriaDocumento.getDescripcion());

				subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto);

				response.put("mensaje", "El Archivo se Actualizo correctamente");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);*/
			}else {

				subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
				subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
				subCategoriaDocumentoDto.setDescripcion(nombreArchivo);
				subCategoriaDocumentoDto.setRuta(rutaArchivo.toString());
				subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
				subCategoriaDocumentoDto.setFecha(fechaDocumento);
				subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
				subCategoriaDocumentoDto.setNombre(nombreDocumento);
				subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);
				subCategoriaDocumentoDto.setHashDocumento(hashCodeDocumento);

				subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion,usuario);

				response.put("mensaje", "El Archivo se guardo correctamente");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
			} if(id_SubcategoriaDocumento > 0) {

				subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
				subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
				subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
				subCategoriaDocumentoDto.setFecha(fechaDocumento);
				subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
				subCategoriaDocumentoDto.setNombre(nombreDocumento);
				subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);

				subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion,usuario);

				response.put("mensaje", "El Archivo se actualizó correctamente");
			}
		}if(id_SubcategoriaDocumento > 0) {
			//buscar informacion del documento
			Optional<SubCategoriaDocumento> documentoOriginal = subCategoriaDocumentoRepository.findById(id_SubcategoriaDocumento);
			subCategoriaDocumentoDto.setHashDocumento(documentoOriginal.get().getHashDocumento());
			subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
			subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
			subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
			subCategoriaDocumentoDto.setFecha(fechaDocumento);
			subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
			subCategoriaDocumentoDto.setNombre(nombreDocumento);
			subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);

			subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion,usuario);

			response.put("mensaje", "El Archivo se actualizó correctamente");
		}

		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);

	}

	private SubCategoriaDocumento existeDocumento(AnuenciaLoteDto anuenciaLoteDto, Long id_docRequerido, String descripcion) {

		SubCategoriaDocumento subCategoriaDocumentoRespuesta = new SubCategoriaDocumento();

		if(anuenciaLoteDto.getSubCategoria().getDocumentosRequeridos() != null && anuenciaLoteDto.getSubCategoria().getDocumentosRequeridos().size() > 0 ) {
			anuenciaLoteDto.getSubCategoria().getDocumentosRequeridos().forEach(SubDocreq ->{
				if(SubDocreq.getId() == id_docRequerido) {
					if(SubDocreq.getSubCategoriaDocumentoDtos() != null && SubDocreq.getSubCategoriaDocumentoDtos().size() > 0) {

						SubDocreq.getSubCategoriaDocumentoDtos().forEach(subCatDoc ->{
							SubCategoriaDocumento subCategoriaDocumento = subCategoriaServiceImpl.getSubCategoriaDocumentos(anuenciaLoteDto.getId(), id_docRequerido, descripcion);
							if(subCategoriaDocumento != null) {
								subCategoriaDocumentoRespuesta.setId(subCategoriaDocumento.getId());
								//subCategoriaDocumentoRespuesta.setNombre(subCategoriaDocumento.getNombre());
								subCategoriaDocumentoRespuesta.setAnuenciaLote(subCategoriaDocumento.getAnuenciaLote());
								subCategoriaDocumentoRespuesta.setDescripcion(subCategoriaDocumento.getDescripcion());
								subCategoriaDocumentoRespuesta.setRuta(subCategoriaDocumento.getRuta());
							}
						});
					}
				}

			});
		}


		return subCategoriaDocumentoRespuesta;
	}
	
	@PutMapping("/actualizarHashSubCategoriaDocumento/{id_documento}")
	public SubCategoriaDocumentoDto actualizarHashSubCategoriaDocumento(@PathVariable("id_documento") Long id_documento, 
			 @RequestBody SubCategoriaDocumentoDto subCategoriaDocumento) {				
		return subCategoriaServiceImpl.actualizaHashSubCategoriaDocumento(id_documento, subCategoriaDocumento);
	} 
	
	@DeleteMapping("/eliminarSubCategoriaDocumento/{id_documento}")
	public ResponseEntity<?> eliminarSubCategoriaDocumento(
			@PathVariable("id_documento") Long id_documento,
			@RequestParam("usuario") String usuarioSesion,
			@RequestParam("columna") String columna) throws Exception{
		Map<String, Object> response = new HashMap<>();
		//String rutaFisica = "C://ANUENCIAFILE";
	//	String rutaFisica = AnuenciaHome.pathFileDocumentos;

			SubCategoriaDocumento recursoDocumento = subCategoriaServiceImpl.getSubCategoriaDocumentoById(id_documento);

			if(recursoDocumento != null) {
				String nombreArchivoDelete = recursoDocumento.getDescripcion();

				if(nombreArchivoDelete != null && nombreArchivoDelete.length() > 0) {
					Path rutaArchivo = Paths.get(recursoDocumento.getRuta()).toAbsolutePath();
					File archivo = rutaArchivo.toFile();
					if(archivo.exists() && archivo.canRead()) {
						archivo.delete();
					}
				}

				if (recursoDocumento.getAnuenciaLote().getAnuencia().getEstatusAnuencia().getCodigo().equals(CON_OBSERVACIONES)) {
					

					this.observacion.updateSubCategoriaDocumentoSolventa(null, recursoDocumento, EVENTO_ELIMINAR,
							usuarioSesion, null, columna);
				} else {
					subCategoriaServiceImpl.eliminarSubCategoriaDocumento(recursoDocumento.getId());
				}

				response.put("mensaje", "El Archivo se Elimino correctamente.");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
			}

		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}

	@GetMapping("/descargarSubCategoriaDoc/{id_Documento}")
	public Map<String, String> descargarSubCategoriaDoc(@PathVariable("id_Documento") Long id_documento) throws IOException {
		Map<String, String> archivodescarga = new HashMap<String, String>();
		SubCategoriaDocumento subCategoriaDocumento = subCategoriaServiceImpl.getSubCategoriaDocumentoById(id_documento);
		
		//System.out.println("ruta:"+subCategoriaDocumento.getRuta());
		
		archivodescarga.put("fileName", subCategoriaDocumento.getDescripcion());
		archivodescarga.put("file", Base64.getEncoder()
				.encodeToString(Files.readAllBytes(
						Paths.get(subCategoriaDocumento.getRuta()).toAbsolutePath())));

		return archivodescarga;
	}
}
