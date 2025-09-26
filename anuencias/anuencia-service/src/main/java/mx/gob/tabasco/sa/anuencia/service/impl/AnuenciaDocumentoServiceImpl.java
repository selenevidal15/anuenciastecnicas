package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_ACTUALIZAR;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_NUEVO;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.CON_OBSERVACIONES;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento.DOCUMENTOS_FIRMADOS;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocSolventaObserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRequeridoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatProveedoresRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaDocumentoMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.AnuenciaDocumentoService;
import mx.gob.tabasco.sa.anuencia.utilerias.GeneradorHash;

@Service("anuenciaDocumentoServiceImpl")
@Transactional(readOnly = true)
public class AnuenciaDocumentoServiceImpl implements AnuenciaDocumentoService {

	@Autowired
	AnuenciaDocumentoRepository anuenciaDocumentoRepository;

	@Autowired
	AnuenciaRepository anuenciaRepository;

	@Autowired
	AnuenciaDocumentoRequeridoRepository anuenciaDocRequRepository;

	@Autowired
	CatProveedoresRepository catProveedorRepository;

	@Autowired
	private ObservacionServiceImpl observacion = new ObservacionServiceImpl();

	private AnuenciaDocumentoMapperImpl anuenciaDocumentoImpl = new AnuenciaDocumentoMapperImpl();
	
	private GeneradorHash generaHash = new GeneradorHash();

	/**
	 * M�todo de gauradar para los documntos de la anuencia
	 * 
	 * @throws Exception
	 */

	@Override
	@Transactional(readOnly = false)
	public AnuenciaDocumentoDto guardarAnuenciaDocumento(AnuenciaDocumentoDto anuenciaDocumentoDto,
			AnuenciaObservacionDto solventar, String usuario) throws Exception {
		Optional<CatProveedores> proveedor = null;
		AnuenciaDocumentoDto anuenciaDoc = null;

		Optional<Anuencia> anuencia = anuenciaRepository.findById(anuenciaDocumentoDto.getIdAnuencia());

		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se ncontro la anuencia " + anuenciaDocumentoDto.getIdAnuencia());
		}

		Optional<AnuenciaDocumentoRequerido> documntoRequerido = anuenciaDocRequRepository
				.findById(anuenciaDocumentoDto.getIdDocRequerido());

		if (!documntoRequerido.isPresent()) {
			throw new RuntimeException(
					"No se encontro el documento requerido " + anuenciaDocumentoDto.getIdDocRequerido());
		}

		if (anuenciaDocumentoDto.getProveedor() != null) {
			proveedor = catProveedorRepository.findById(anuenciaDocumentoDto.getProveedor().getId());
		}

		if (anuenciaDocumentoDto.getId() != null && anuenciaDocumentoDto.getDescripcionDocumento() == null
				&& anuenciaDocumentoDto.getRutaDocumento() == null) {
			Optional<AnuenciaDocumento> documentoOriginal = anuenciaDocumentoRepository
					.findById(anuenciaDocumentoDto.getId());

			if (!documentoOriginal.isPresent()) {
				throw new RuntimeException("No se encontro el documento original " + anuenciaDocumentoDto.getId());
			}
			anuenciaDocumentoDto.setRutaDocumento(documentoOriginal.get().getRutaDocumento());
			anuenciaDocumentoDto.setDescripcionDocumento(documentoOriginal.get().getDescripcionDocumento());
		}

		AnuenciaDocumento anuenciaDocumento = anuenciaDocumentoImpl.populateAnuenciaDocumento(anuenciaDocumentoDto,
				anuencia.get(), documntoRequerido.get(), proveedor != null ? proveedor.get() : null);

		if (anuencia.get().getEstatusAnuencia().getCodigo().equals(CON_OBSERVACIONES)) {
			if (solventar != null && solventar.getId() != null) {
				solventar.setFechaDatoFinal(new Date());

				solventar.setUsuarioDatoFinal(usuario);
				
				if(solventar.equals(EstatusObservacion.OBSERVADO) || solventar.equals(EstatusObservacion.SOLVENTADA)) {
					solventar.setCodigoEstatusObservacion(EstatusObservacion.SOLVENTADA);
				}else {
					solventar.setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);
				}
				
				this.observacion.actualizarAnuenciaObservacion(solventar, solventar.getId());

				anuenciaDoc = anuenciaDocumentoImpl
						.mapAnuenciaDocumento(anuenciaDocumentoRepository.save(anuenciaDocumento));

				anuenciaDoc.setTransaccionObservacion(Boolean.TRUE);
			} else {

				if (anuenciaDocumento.getId() != null) {
					AnuenciaDocSolventaObserDto obs = this.observacion.updateAnuenciaDocumentoSolventa(solventar, anuenciaDocumento, EVENTO_ACTUALIZAR,
							usuario, null, null);

					anuenciaDoc = anuenciaDocumentoImpl
							.mapAnuenciaDocumento(anuenciaDocumentoRepository.save(anuenciaDocumento));

					if(obs.getAplico().equals(Boolean.TRUE)) {
						anuenciaDoc.setTransaccionObservacion(Boolean.TRUE);
					}else {
						anuenciaDoc.setTransaccionObservacion(Boolean.FALSE);
					}
					
				} else {
					anuenciaDoc = anuenciaDocumentoImpl
							.mapAnuenciaDocumento(anuenciaDocumentoRepository.save(anuenciaDocumento));

					AnuenciaDocSolventaObserDto obs = this.observacion.updateAnuenciaDocumentoSolventa(solventar, anuenciaDocumento, EVENTO_NUEVO,
							usuario, null, null);
					
					if(obs.getAplico().equals(Boolean.TRUE)) {
						anuenciaDoc.setTransaccionObservacion(Boolean.TRUE);
					}else {
						anuenciaDoc.setTransaccionObservacion(Boolean.FALSE);
					}
				}
			}
		} else {
			anuenciaDoc = anuenciaDocumentoImpl
					.mapAnuenciaDocumento(anuenciaDocumentoRepository.save(anuenciaDocumento));
		}

		return anuenciaDoc;

	}

	/*
	 * M�todo para eliminar el documento de la anuencia
	 */
	@Override
	@Transactional(readOnly = false)
	public void eliminarAnuenciaDocumento(Long idAnuenciaDocumento) {

		Optional<AnuenciaDocumento> anuenciaDocumento = anuenciaDocumentoRepository.findById(idAnuenciaDocumento);

		if (!anuenciaDocumento.isPresent()) {
			throw new RuntimeException("No se ncontro el documento de la anuencia" + " " + idAnuenciaDocumento);
		}

		try {
			anuenciaDocumentoRepository.delete(anuenciaDocumento.get());
		} catch (Exception e) {
			throw new RuntimeException("El documento no se elimino correctamente.");
		}
	}

	/**
	 * @return
	 */
	@Override
	public AnuenciaDocumentoDto getAnuenciasDocumento(Long idAnuencia) {

		if (StringUtils.isEmpty(idAnuencia)) {
			throw new RuntimeException("No se obtuvo el id de la anuencia para poder obtener sus documentos.");
		}

		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(idAnuencia);

		if (!anuenciaConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta de la anuencia.");
		}

		/**
		 * 
		 */
		AnuenciaDocumento anuenciaDocumento = new AnuenciaDocumento();
		anuenciaDocumento.setAnuencia(anuenciaConsulta.get());
		anuenciaDocumento.setBorrado(Boolean.FALSE);

		Optional<AnuenciaDocumento> anuenciaDoc = anuenciaDocumentoRepository.findOne(Example.of(anuenciaDocumento));

		// TODO Auto-generated method stub
		return this.anuenciaDocumentoImpl.mapAnuenciaDocumento(anuenciaDoc.get());
	}

	@Override
	public List<AnuenciaDocumentoDto> getAnuenciasDocumentos(Long idAnuencia) {
		if (StringUtils.isEmpty(idAnuencia)) {
			throw new RuntimeException("No se obtuvo el id de la anuencia para poder obtener sus documentos.");
		}

		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(idAnuencia);

		if (!anuenciaConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta de la anuencia.");
		}

		List<AnuenciaDocumento> listaDocumentos = anuenciaDocumentoRepository
				.findByAnuenciaAndBorrado(anuenciaConsulta.get(), Boolean.FALSE);

		return this.anuenciaDocumentoImpl.mapAnuenciaDocumentos(listaDocumentos);
	}

	@Override
	public AnuenciaDocumento getAnuenciaDocumentoById(Long idAnuenciaDocumento) {

		Optional<AnuenciaDocumento> anuenciaDocumentoConsulta = anuenciaDocumentoRepository
				.findById(idAnuenciaDocumento);

		if (!anuenciaDocumentoConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento de la anuencia.");
		}

		return anuenciaDocumentoConsulta.get();
	}

	@Override
	public AnuenciaDocumentoDto getById(Long idAnuenciaDocumento) {

		Optional<AnuenciaDocumento> anuenciaDocumentoConsulta = anuenciaDocumentoRepository
				.findById(idAnuenciaDocumento);

		if (!anuenciaDocumentoConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento de la anuencia.");
		}

		return anuenciaDocumentoImpl.mapAnuenciaDocumento(anuenciaDocumentoConsulta.get());
	}

	@Override
	public AnuenciaDocumento getAnuenciaDocumento(Long idAnuencia, Long idDocumentoRequerido) {

		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(idAnuencia);

		if (!anuenciaConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta de la anuencia.");
		}

		Optional<AnuenciaDocumentoRequerido> docuementoRequeridoConsulta = anuenciaDocRequRepository
				.findById(idDocumentoRequerido);

		if (!docuementoRequeridoConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento requerido.");
		}

		AnuenciaDocumentoRequerido anuenciaDocumentoRequerido = new AnuenciaDocumentoRequerido();
		anuenciaDocumentoRequerido.setId(docuementoRequeridoConsulta.get().getId());

		AnuenciaDocumento anuenciaDocumento = new AnuenciaDocumento();
		anuenciaDocumento.setAnuencia(anuenciaConsulta.get());
		anuenciaDocumento.setDocumentoRequerido(anuenciaDocumentoRequerido);

		Optional<AnuenciaDocumento> anuenciaDocumentoGuardado = anuenciaDocumentoRepository
				.findOne(Example.of(anuenciaDocumento));

		if (anuenciaDocumentoGuardado.isPresent()) {
			return anuenciaDocumentoGuardado.get();
		}

		return null;

	}
	
	
	@Override
	@Transactional
	public AnuenciaDocumentoDto actualizaHashDocumento(Long id_documento, AnuenciaDocumentoDto documentoDto) {
		
		AnuenciaDocumentoDto documentoResultado = new AnuenciaDocumentoDto();
		
		Optional<AnuenciaDocumento> documentoUpdate = anuenciaDocumentoRepository.findById(id_documento);
		
		if (!documentoUpdate.isPresent()) {
			throw new RuntimeException("No se encontro el documento de la anuencia => " + id_documento);
		}
		
		if (documentoDto.getNumeroCertificado() != null)
		    documentoUpdate.get().setNumeroCertificado(documentoDto.getNumeroCertificado());
		
		if (documentoDto.getSelloDigital() != null)
			documentoUpdate.get().setSelloDigital(documentoDto.getSelloDigital());
		
		if (documentoDto.getNumeroCertificadoOficio() != null)
			documentoUpdate.get().setNumeroCertificadoOficio(documentoDto.getNumeroCertificadoOficio());
		
		if (documentoDto.getSelloDigitalOficio() != null)
			documentoUpdate.get().setSelloDigitalOficio(documentoDto.getSelloDigitalOficio());
		
		anuenciaDocumentoRepository.save(documentoUpdate.get());
		
		
		documentoResultado = anuenciaDocumentoImpl.mapAnuenciaDocumento(documentoUpdate.get());		
		return documentoResultado;
	}
	

	@Override
	public List<AnuenciaDocumentorequeridoDto> getAnuenciasDocumentosRequeridos(Long idAnuencia, String tipo) {
		List<AnuenciaDocumentosMapDto> anuenciaDocumentosMapDtos = new ArrayList<AnuenciaDocumentosMapDto>();
		List<AnuenciaDocumentoRequerido> anuenciaDocumentoRequeridos = new ArrayList<AnuenciaDocumentoRequerido>();
		List<AnuenciaDocumentoRequerido> anuenciaDocumentoRequeridosFiltro = new ArrayList<AnuenciaDocumentoRequerido>();
		
		AnuenciaDocumentoRequerido anuenciaDocRequeridoTipo = new AnuenciaDocumentoRequerido();

		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(idAnuencia);

		if (!anuenciaConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta de la anuencia.");
		}

		anuenciaDocRequeridoTipo.setTipoAnuencia(anuenciaConsulta.get().getTipoAnuencia());
		anuenciaDocRequeridoTipo.setActivo(Boolean.TRUE);

		anuenciaDocumentoRequeridos = anuenciaDocRequRepository.findAll(Example.of(anuenciaDocRequeridoTipo));

		if (!anuenciaDocumentoRequeridos.isEmpty() && anuenciaDocumentoRequeridos.size() > 0) {

	
			for(AnuenciaDocumentoRequerido filtrarDoc:anuenciaDocumentoRequeridos ) {
				if(tipo != null && tipo.equals("DOCUMENTOS_FIRMADOS")) {
					if(filtrarDoc != null && filtrarDoc.getDocumento().getTipo().getDescripcion().equals(DOCUMENTOS_FIRMADOS)) {
						anuenciaDocumentoRequeridosFiltro.add(filtrarDoc);
					}
				}else {
					if(filtrarDoc != null && (!filtrarDoc.getDocumento().getTipo().getDescripcion().equals(DOCUMENTOS_FIRMADOS)) 
							                  || !filtrarDoc.getOpcional() ) {
						if (filtrarDoc.getDocumento().getCodigo().equals("9"))
							filtrarDoc.setOpcional(true);
						anuenciaDocumentoRequeridosFiltro.add(filtrarDoc);
					}
				}				
			}
			
			anuenciaDocumentoRequeridosFiltro.forEach(anuenciaDocRequerido -> {
								
				List<AnuenciaDocumento> listDocAnuenciaSave = new ArrayList<AnuenciaDocumento>();

				AnuenciaDocumentoRequerido anuenciaDocumentoRequerido = new AnuenciaDocumentoRequerido();
				anuenciaDocumentoRequerido.setId(anuenciaDocRequerido.getId());

				AnuenciaDocumento anuenciaDocumento = new AnuenciaDocumento();
				anuenciaDocumento.setAnuencia(anuenciaConsulta.get());
				anuenciaDocumento.setDocumentoRequerido(anuenciaDocumentoRequerido);
				anuenciaDocumento.setBorrado(Boolean.FALSE);

				listDocAnuenciaSave = anuenciaDocumentoRepository.findAll(Example.of(anuenciaDocumento));

				if (!listDocAnuenciaSave.isEmpty() && listDocAnuenciaSave.size() > 0) {
					AnuenciaDocumentosMapDto anuenciaDocumentosMapDto = new AnuenciaDocumentosMapDto();
					anuenciaDocumentosMapDto.setAnuenciaDocumentos(listDocAnuenciaSave);
					anuenciaDocumentosMapDto
							.setAnuenciaDocumentoRequerido(listDocAnuenciaSave.get(0).getDocumentoRequerido());

					anuenciaDocumentosMapDtos.add(anuenciaDocumentosMapDto);
				} else {
					AnuenciaDocumentosMapDto anuenciaDocumentosMapDto = new AnuenciaDocumentosMapDto();
					anuenciaDocumentosMapDto.setAnuenciaDocumentoRequerido(anuenciaDocRequerido);

					anuenciaDocumentosMapDtos.add(anuenciaDocumentosMapDto);
				}
			});
		}

		return this.anuenciaDocumentoImpl.mapAnuenciaDocRequeridos(anuenciaDocumentosMapDtos);

	}

	@Override
	@Transactional
	public ResponseEntity<?> guardarArchivo(MultipartFile archivo, Long id_anuencia, Long id_docRequerido,
			Long id_documento, String anuenciaObservacionDto, Long proveedor, String nombreDocumento,
			Date fechaDocumento, String usuario, String numeroCertificado, String selloDigital,
			String numeroCertificadoOficio, String selloDigitalOficio) throws Exception {
		
		// Declaracion de variables
		Map<String, Object> response = new HashMap<>();
		AnuenciaDocumentoDto anuenciaDocumentoDto = new AnuenciaDocumentoDto();
		String nombreArchivoTemporal = null;
		String extension = null;
		String nombreArchivo = null;
		String rutaFisica = null;
		int lastIndexOf = 0;
		
		AnuenciaObservacionDto observacion = null;
		
		if(anuenciaObservacionDto != null) {
			observacion =new ObjectMapper().readValue(anuenciaObservacionDto,AnuenciaObservacionDto.class);
		}
		
		CatProveedoresDto proveedorDto = new CatProveedoresDto();
		if (proveedor > 0) {
			proveedorDto.setId(proveedor);
		}

		Calendar fecha = Calendar.getInstance();
		Integer annio = fecha.get(Calendar.YEAR);
		Integer segundo = fecha.get(Calendar.SECOND);

		// Se crea la variable para la rura fisica a guardar
		rutaFisica = AnuenciaHome.pathFileDocumentos + annio + AnuenciaHome.separator + "ArchivoAnuencia"
				+ AnuenciaHome.separator + id_anuencia + AnuenciaHome.separator;

		// Se crea la ruta en el directorio
		File directorio = new File(rutaFisica);
		if (!directorio.exists()) {
			if (directorio.mkdirs()) {
				System.out.println("El directorio fue creado.");
			} else {
				System.out.println("Error al crear el directorio");
			}
		}
				
		// AnuenciaDto anuenciaDto = anuenciaServiceImpl.getAnuenciaById(idAnuencia);

		if (archivo != null && !archivo.isEmpty()) {
			nombreArchivoTemporal = "" + id_anuencia + id_docRequerido + segundo + archivo.getOriginalFilename();
			String hashCodeDocumento = GeneradorHash.obtenerHashByte(archivo.getBytes(), generaHash.SHA256);

			// Calcula el tama�o de la extension
			lastIndexOf = nombreArchivoTemporal.lastIndexOf(".");

			// Se obtiene la extension
			extension = nombreArchivoTemporal.substring(lastIndexOf);

			// nombre del archivo a guardar en el directorio
			nombreArchivo = nombreArchivoTemporal.replace(extension, "").replaceAll("[^\\dA-Za-z]", "")
					.replaceAll("[\\W]|_", "").replaceAll("[^a-zA-Z0-9]", "") + extension;

			// ruta del archivo
			Path rutaArchivo = Paths.get(rutaFisica).resolve(nombreArchivo).toAbsolutePath();

			// String nombreArchivo = id_anuencia + "-" + id_docRequerido +
			// archivo.getOriginalFilename();
			// método para buscar el archivo anterior del cliente
			// AnuenciaDocumento anuenciaDocumento =
			// anuenciaDocumentoServiceImpl.getAnuenciaDocumento(id_anuencia,
			// id_docRequerido);
			// Objeto con observacion a solventar.

			try {
				/*
				 * if(anuenciaDocumento != null) { String nombreArchivoAnterior =
				 * anuenciaDocumento.getNombreArchivo();
				 *
				 * if (nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
				 * Path rutaArchivoAnterior =
				 * Paths.get(rutaFisica).resolve(nombreArchivoAnterior) .toAbsolutePath(); File
				 * archivoAnterior = rutaArchivoAnterior.toFile();
				 *
				 * if (observacion != null && observacion.getId() != null) { Boolean iguales =
				 * Boolean.TRUE;
				 *
				 *
				 * BufferedReader fileNew = new BufferedReader(new
				 * InputStreamReader(archivo.getInputStream())); BufferedReader fileBack = new
				 * BufferedReader(new FileReader(archivoAnterior));
				 *
				 * String sCadena1 = fileNew.readLine(); String sCadena2 = fileBack.readLine();
				 *
				 * while ((sCadena1!=null) && (sCadena2!=null) && iguales) { if
				 * (!sCadena1.equals(sCadena2)) iguales = false; sCadena1 = fileNew.readLine();
				 * sCadena2 = fileBack.readLine(); }
				 *
				 * if ((iguales) && (sCadena1==null) && (sCadena2==null)) { throw new
				 * RuntimeException("No se encontraron cambios al archivo para solventar la observaci�n revise por favor."
				 * ); } }
				 *
				 * if(archivoAnterior.exists() && archivoAnterior.canRead()) {
				 * archivoAnterior.delete(); Files.copy(archivo.getInputStream(), rutaArchivo);
				 * } }
				 *
				 * } else {
				 */
				Files.copy(archivo.getInputStream(), rutaArchivo);
				// }

			} catch (IOException e) {
				response.put("mensaje", "Error al subir el archivo"+e.getMessage());
				response.put("error", "Error al subir el archivo");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}

			/*
			 * if(anuenciaDocumento != null) {
			 * anuenciaDocumentoDto.setId(anuenciaDocumento.getId());
			 * anuenciaDocumentoDto.setIdAnuencia(id_anuencia);
			 * anuenciaDocumentoDto.setNombreArchivo(nombreArchivo);
			 * anuenciaDocumentoDto.setRutaArchivo(rutaArchivo.toString());
			 * anuenciaDocumentoDto.setIdDocRequerido(id_docRequerido);
			 *
			 * anuenciaDocumentoServiceImpl.guardarAnuenciaDocumento(anuenciaDocumentoDto,
			 * observacion != null ? observacion: null);
			 *
			 * response.put("mensaje", "El Archivo se Actualizo correctamente");
			 *
			 * return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
			 * }else {
			 */
			anuenciaDocumentoDto.setIdAnuencia(id_anuencia);
			anuenciaDocumentoDto.setId(id_documento > 0 ? id_documento : null);
			anuenciaDocumentoDto.setDescripcionDocumento(nombreArchivo);
			anuenciaDocumentoDto.setRutaDocumento(rutaArchivo.toString());
			anuenciaDocumentoDto.setIdDocRequerido(id_docRequerido);
			anuenciaDocumentoDto.setFechaDocumento(fechaDocumento);
			anuenciaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
			anuenciaDocumentoDto.setNombreDocumento(nombreDocumento);
			anuenciaDocumentoDto.setBorrado(Boolean.FALSE);
			anuenciaDocumentoDto.setHashDocumento(hashCodeDocumento);
			
			if (numeroCertificado != null)
               anuenciaDocumentoDto.setNumeroCertificado(numeroCertificado);
				
			if (selloDigital != null)
			   anuenciaDocumentoDto.setSelloDigital(selloDigital);
				
			if (numeroCertificadoOficio != null)
			   anuenciaDocumentoDto.setNumeroCertificadoOficio(numeroCertificadoOficio);
				
			if (selloDigitalOficio != null)	
			   anuenciaDocumentoDto.setSelloDigitalOficio(selloDigitalOficio);

			AnuenciaDocumentoDto doc = guardarAnuenciaDocumento(anuenciaDocumentoDto, observacion, usuario);

			response.put("documento", doc);
			response.put("mensaje", "El Archivo se guardo correctamente");

			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
		} else if (id_documento > 0) {
			//buscar informacion del documento
			//AnuenciaDocumentoDto datosDocumento = 	
			Optional<AnuenciaDocumento> documentoOriginal = anuenciaDocumentoRepository.findById(id_documento);
			anuenciaDocumentoDto.setHashDocumento(documentoOriginal.get().getHashDocumento());
			
			anuenciaDocumentoDto.setIdAnuencia(id_anuencia);
			anuenciaDocumentoDto.setId(id_documento > 0 ? id_documento : null);
			anuenciaDocumentoDto.setIdDocRequerido(id_docRequerido);
			anuenciaDocumentoDto.setFechaDocumento(fechaDocumento);
			anuenciaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
			anuenciaDocumentoDto.setNombreDocumento(nombreDocumento);
			anuenciaDocumentoDto.setBorrado(Boolean.FALSE);

			AnuenciaDocumentoDto doc =  guardarAnuenciaDocumento(anuenciaDocumentoDto, observacion, usuario);

			response.put("documento", doc);
			response.put("mensaje", "El Archivo se actualiz� correctamente");

			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
		}
		// }

		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
}
