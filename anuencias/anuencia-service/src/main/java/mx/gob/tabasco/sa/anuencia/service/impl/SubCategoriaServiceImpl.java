package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_ACTUALIZAR;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_NUEVO;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.CON_OBSERVACIONES;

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
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.Tuple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import mx.gob.tabasco.sa.anuencia.data.bean.LoteDocumentosAnuencia;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDto;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.CatProveedores;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.PartidaSubCategoria;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaLoteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatProveedoresRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PartidaCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRequeridoRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.SubCategoriaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.SubCategoriaService;

@Service("subCategoriaServiceImpl")
@Transactional(readOnly = true)
public class SubCategoriaServiceImpl implements SubCategoriaService {
	@Autowired
	private CatalogoCategoriaRepository catalogoCategoriaRepository;

	@Autowired
	private CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;

	@Autowired
	private SubCategoriaDocumentoRepository subCategoriaDocumentoRepository;

	@Autowired
	private AnuenciaLoteRepository anuenciaLoteRepository;

	@Autowired
	private SubCategoriaDocumentoRequeridoRepository subCategoriaDocumentoRequeridoRepository;

	@Autowired
	CatProveedoresRepository catProveedorRepository;
	
	@Autowired
	PartidaCategoriaRepository partidaCategoriaRepository;
	
	@Autowired
	CatalogoPartidaRepository catalogoPartidaRepository;

	@Autowired
	private ObservacionServiceImpl observacion = new ObservacionServiceImpl();

	private SubCategoriaMapperImpl subCategoriaMapperImpl = new SubCategoriaMapperImpl();

	@Autowired
	private AnuenciaLoteServiceImpl anuenciaLoteServiceImpl = new AnuenciaLoteServiceImpl();

	
	@Autowired
	private EntityManager em;
	
	@Override
	public List<LoteDocumentosAnuencia> getLoteDocumentosAnuencia(Long idAnuencia){
		String sql = "   SELECT sd.cve_anuencia_lote idLote, al.numero_lote numeroLote, sd.desc_documento descripcion, sd.nombre_documento nombre, "+
					 " 		    sd.ruta_documento ruta, sd.hash_documento hashDocumento," +
					 "          cd.desc_documento tipoDocumento" + 
	                 "     FROM subcategoria_documento sd " +
	                 "	  inner join anuencia_lotes al on al.cve_anuencia_lote = sd.cve_anuencia_lote " +
	                 "	  inner join subcategoria_documentos_requeridos sdr on sdr.cve_subcategoria_documento_requerido = sd.cve_subcategoria_documento_requerido " +
	                 "    inner join cat_documentos cd on cd.cve_documento = sdr.cve_documento " +
			         "    WHERE al.cve_anuencia = " + idAnuencia +
			         "      AND sd.borrado = 0 " +
			         "	ORDER BY al.numero_lote, sd.cve_subcategoria_documento"	; 
		
		Query nativeQuery = em.createNativeQuery(sql, Tuple.class);
		
		List<Tuple> tuples = nativeQuery.getResultList();
		return tuples.stream()
				 .map(t -> new LoteDocumentosAnuencia(t.get("idLote", Integer.class).longValue(), t.get("numeroLote", Integer.class).longValue(), 
						 t.get("tipoDocumento", String.class), 
						 t.get("descripcion", String.class), t.get("nombre", String.class), t.get("ruta", String.class), t.get("hashDocumento", String.class) ))
				 .collect(Collectors.toList());		
	}
	
	@Override
	public List<SubCategoriaDto> list() {
		// TODO Auto-generated method stub
		List<SubCategoriaDto> listaResponse = new ArrayList<SubCategoriaDto>();

		List<CatalogoSubCategorias> listaConsulta = catalogoSubCategoriaRepository.findAll();

		if (!listaConsulta.isEmpty()) {
			listaResponse.addAll(subCategoriaMapperImpl.mapSubCategorias(listaConsulta));
		}

		return listaResponse;
	}

	@Override
	public SubCategoriaDocumento getSubCategoriaDocumentoById(Long idSubCategoriaDocumento) {
		Optional<SubCategoriaDocumento> subCategoriaDoc = subCategoriaDocumentoRepository
				.findById(idSubCategoriaDocumento);

		if (!subCategoriaDoc.isPresent()) {
			throw new RuntimeException("No se encontrï¿½ el documento de la subcategoria => " + idSubCategoriaDocumento);
		}

		return subCategoriaDoc.get();
	}

	@Override
	public SubCategoriaDocumento getSubCategoriaDocumentos(Long idLote, Long idDocumentoRequerido, String descripcion) {

		Optional<AnuenciaLote> anuenciaLoteConsulta = anuenciaLoteRepository.findById(idLote);

		if (!anuenciaLoteConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta del lote.");
		}

		Optional<SubCategoriaDocumentoRequerido> subCategoriaDocRequerdio = subCategoriaDocumentoRequeridoRepository
				.findById(idDocumentoRequerido);

		if (!subCategoriaDocRequerdio.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento requerido.");
		}

		SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();
		subCategoriaDocumentoRequerido.setId(subCategoriaDocRequerdio.get().getId());

		SubCategoriaDocumento subCategoriaDocumento = new SubCategoriaDocumento();
		subCategoriaDocumento.setAnuenciaLote(anuenciaLoteConsulta.get());
		subCategoriaDocumento.setSubCategoriaDocumentoRequerido(subCategoriaDocumentoRequerido);
		subCategoriaDocumento.setDescripcion(descripcion);

		Optional<SubCategoriaDocumento> subCategoriaDocConsulta = subCategoriaDocumentoRepository
				.findOne(Example.of(subCategoriaDocumento));

		if (subCategoriaDocConsulta.isPresent()) {
			return subCategoriaDocConsulta.get();
		}

		return null;

	}

	@Override
	@Transactional(readOnly = false)
	public SubCategoriaDocumentoDto guardarSubCategoriaDocumento(SubCategoriaDocumentoDto subCategoriaDocumentoDto,
			AnuenciaObservacionDto solventar, String usuario) throws Exception {
		Optional<CatProveedores> proveedor = null;
		SubCategoriaDocumentoDto subCategoriaDto = null;

		Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository
				.findById(subCategoriaDocumentoDto.getIdAnuenciaLote());

		if (!anuenciaLote.isPresent()) {
			throw new RuntimeException(
					"No se ncontro el lote de la anuencia " + subCategoriaDocumentoDto.getIdAnuenciaLote());
		}

		Optional<SubCategoriaDocumentoRequerido> subCategoriaDocRequerdio = subCategoriaDocumentoRequeridoRepository
				.findById(subCategoriaDocumentoDto.getIdDocumentoRequerido());

		if (!subCategoriaDocRequerdio.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento requerido.");
		}

		if (subCategoriaDocumentoDto.getProveedor() != null) {
			proveedor = catProveedorRepository.findById(subCategoriaDocumentoDto.getProveedor().getId());
		}

		if (subCategoriaDocumentoDto.getId() != null && subCategoriaDocumentoDto.getDescripcion() == null
				&& subCategoriaDocumentoDto.getRuta() == null) {
			Optional<SubCategoriaDocumento> documentoOriginal = subCategoriaDocumentoRepository
					.findById(subCategoriaDocumentoDto.getId());

			if (!documentoOriginal.isPresent()) {
				throw new RuntimeException("No se encontro el documento original " + subCategoriaDocumentoDto.getId());
			}

			subCategoriaDocumentoDto.setRuta(documentoOriginal.get().getRuta());
			subCategoriaDocumentoDto.setDescripcion(documentoOriginal.get().getDescripcion());
		}

		SubCategoriaDocumento subCategoriaDocumento = subCategoriaMapperImpl.populateSubCategoriaDocumento(
				subCategoriaDocumentoDto, anuenciaLote.get(), subCategoriaDocRequerdio.get(),
				proveedor != null ? proveedor.get() : null);

		if (anuenciaLote.get().getAnuencia().getEstatusAnuencia().getCodigo().equals(CON_OBSERVACIONES)) {
			if (solventar != null && solventar.getId() != null) {
				solventar.setFechaDatoFinal(new Date());

				solventar.setUsuarioDatoFinal(usuario);
				solventar.setCodigoEstatusObservacion(EstatusObservacion.SOLVENTADA);
				
				this.observacion.actualizarAnuenciaObservacion(solventar, solventar.getId());

				subCategoriaDto = this.subCategoriaMapperImpl
						.mapSubCategoriaDocumento(subCategoriaDocumentoRepository.save(subCategoriaDocumento));

			} else {

				if (subCategoriaDocumento.getId() != null) {
					this.observacion.updateSubCategoriaDocumentoSolventa(solventar, subCategoriaDocumento,
							EVENTO_ACTUALIZAR, usuario, null, null);

					subCategoriaDto = this.subCategoriaMapperImpl
							.mapSubCategoriaDocumento(subCategoriaDocumentoRepository.save(subCategoriaDocumento));
				} else {
					subCategoriaDto = this.subCategoriaMapperImpl
							.mapSubCategoriaDocumento(subCategoriaDocumentoRepository.save(subCategoriaDocumento));

					this.observacion.updateSubCategoriaDocumentoSolventa(solventar, subCategoriaDocumento, EVENTO_NUEVO,
							usuario, null, null);
				}
			}
		} else {
			subCategoriaDto = this.subCategoriaMapperImpl
					.mapSubCategoriaDocumento(subCategoriaDocumentoRepository.save(subCategoriaDocumento));
		}

		return subCategoriaDto;
	}
	
	@Override
	@Transactional(readOnly = false)
	public SubCategoriaDocumentoDto actualizaHashSubCategoriaDocumento(Long id_documento, SubCategoriaDocumentoDto subCategoriaDocumentoDto) {
		Optional<CatProveedores> proveedor = null;
		SubCategoriaDocumentoDto subCategoriaDto = null;
				
		Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository
				.findById(subCategoriaDocumentoDto.getIdAnuenciaLote());

		if (!anuenciaLote.isPresent()) {
			throw new RuntimeException(
					"No se encontro el lote de la anuencia " + subCategoriaDocumentoDto.getIdAnuenciaLote());
		}
		
		Optional<SubCategoriaDocumentoRequerido> subCategoriaDocRequerdio = subCategoriaDocumentoRequeridoRepository
				.findById(subCategoriaDocumentoDto.getIdDocumentoRequerido());

		if (!subCategoriaDocRequerdio.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento requerido.");
		}
		
		if (subCategoriaDocumentoDto.getProveedor() != null) {
			proveedor = catProveedorRepository.findById(subCategoriaDocumentoDto.getProveedor().getId());
		}
		
		if (subCategoriaDocumentoDto.getId() != null && subCategoriaDocumentoDto.getDescripcion() == null
				&& subCategoriaDocumentoDto.getRuta() == null) {
			Optional<SubCategoriaDocumento> documentoOriginal = subCategoriaDocumentoRepository
					.findById(subCategoriaDocumentoDto.getId());

			if (!documentoOriginal.isPresent()) {
				throw new RuntimeException("No se encontro el documento original " + subCategoriaDocumentoDto.getId());
			}

			subCategoriaDocumentoDto.setRuta(documentoOriginal.get().getRuta());
			subCategoriaDocumentoDto.setDescripcion(documentoOriginal.get().getDescripcion());
			//subCategoriaDocumentoDto.setNombre(documentoOriginal.get().getNombre());
			//subCategoriaDocumentoDto.setFecha(documentoOriginal.get().getFecha());
			//subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);
			//subCategoriaDocumentoDto.setHashDocumento(documentoOriginal.get().getHashDocumento());
		}
		
		/*if (subCategoriaDocumentoDto.getNumeroCertificado() != null) {
			
		}
		
		if (subCategoriaDocumentoDto.getSelloDigital() != null) {
			
		}*/
		
		subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);
		
		SubCategoriaDocumento subCategoriaDocumento = subCategoriaMapperImpl.populateSubCategoriaDocumento(
				subCategoriaDocumentoDto, anuenciaLote.get(), subCategoriaDocRequerdio.get(),
				proveedor != null ? proveedor.get() : null);
		
	     subCategoriaDto = this.subCategoriaMapperImpl
			.mapSubCategoriaDocumento(subCategoriaDocumentoRepository.save(subCategoriaDocumento));
	     
	     return subCategoriaDto;
    }

	/*
	 * Mï¿½todo para eliminar el documento del lote
	 */
	@Override
	@Transactional(readOnly = false)
	public void eliminarSubCategoriaDocumento(Long idSubCategoriaDocumento) {

		Optional<SubCategoriaDocumento> subCategoriaDocumento = subCategoriaDocumentoRepository
				.findById(idSubCategoriaDocumento);

		if (!subCategoriaDocumento.isPresent()) {
			throw new RuntimeException("No se ncontro el documento del lote" + " " + idSubCategoriaDocumento);
		}

		try {
			subCategoriaDocumentoRepository.delete(subCategoriaDocumento.get());
		} catch (Exception e) {
			throw new RuntimeException("El documento no se elimino correctamente.");
		}
	}

	@Override
	public List<SubCategoriaDto> listByCategoria(Long idCategoria, Long idPartida) {
		// TODO Auto-generated method stub
		Optional<CatalogoCategorias> categoria = catalogoCategoriaRepository.findById(idCategoria);
		List<SubCategoriaDto> listaResponse = new ArrayList<>();
		List<CatalogoSubCategorias> subCategoriasFilter = new ArrayList<>(); 

		if (!categoria.isPresent()) {
			throw new RuntimeException("No se encontrï¿½ la categoria -> " + idCategoria);
		}
		
		Optional<CatalogoPartidas> partidaConsulta = catalogoPartidaRepository.findById(idPartida);

		if (!partidaConsulta.isPresent()) {
			throw new RuntimeException("No se encontró la partida -> " + idPartida);
		}
		
		List<PartidaSubCategoria> listaSubcategoriaPartida = partidaCategoriaRepository.findByPartidaAndActivo(partidaConsulta.get(), true);		
		

		List<CatalogoSubCategorias> listaConsulta = catalogoSubCategoriaRepository.findByCategoriaAndActivo(categoria.get(), true);
		
		if (!listaConsulta.isEmpty() && !listaSubcategoriaPartida.isEmpty()) {
			for(CatalogoSubCategorias subCategoria: listaConsulta) {
				for(PartidaSubCategoria partidaSubCategoria :  listaSubcategoriaPartida) {
					if(subCategoria.getId() == partidaSubCategoria.getSubcategorias().getId()) {
						subCategoriasFilter.add(subCategoria);
					}
				}
			}
		}

		if (!subCategoriasFilter.isEmpty() && subCategoriasFilter.size() > 0) {
			listaResponse.addAll(subCategoriaMapperImpl.mapSubCategorias(subCategoriasFilter));
		}

		return listaResponse;
	}

	@Override
	public SubCategoriaDocumentoRequerido getSubCategoriaDocumentoRequeridoById(Long idSubDocRequerido) {
		Optional<SubCategoriaDocumentoRequerido> subCategoriaDocumentoRequerido = subCategoriaDocumentoRequeridoRepository
				.findById(idSubDocRequerido);

		if (!subCategoriaDocumentoRequerido.isPresent()) {
			throw new RuntimeException(
					"No se encontrï¿½ el documento requerido de la subcategoria => " + idSubDocRequerido);
		}

		return subCategoriaDocumentoRequerido.get();
	}

	@Override
	public SubCategoriaDocumentoDto getByIdSubCatDocumento(Long idSubCatDocumento) {

		Optional<SubCategoriaDocumento> subCategoriaDocConsulta = subCategoriaDocumentoRepository
				.findById(idSubCatDocumento);

		if (!subCategoriaDocConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo el documento de la anuencia.");
		}

		return subCategoriaMapperImpl.mapSubCategoriaDocumento(subCategoriaDocConsulta.get());
	}

	@Override
	@Transactional
	public ResponseEntity<?> subirArchivo(MultipartFile archivo, Long id_lote, Long id_docRequerido,
			Long id_SubcategoriaDocumento, String anuenciaObservacionDto, Long proveedor, String nombreDocumento,
			Date fechaDocumento, String usuario, String hashDocumento, String numeroCertificado, String selloDigital,
			String numeroCertificadoOficio, String selloDigitalOficio) throws Exception {

		// Declaracion de variables
		Map<String, Object> response = new HashMap<>();
		SubCategoriaDocumentoDto subCategoriaDocumentoDto = new SubCategoriaDocumentoDto();
		AnuenciaObservacionDto observacion = new AnuenciaObservacionDto();
		
		if(anuenciaObservacionDto != null) {
			observacion =new ObjectMapper().readValue(anuenciaObservacionDto,
					AnuenciaObservacionDto.class);
		}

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

		SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = getSubCategoriaDocumentoRequeridoById(id_docRequerido);

		rutaFisica = AnuenciaHome.pathFileDocumentos + annio + AnuenciaHome.separator + anuenciaLoteDto.getIdAnuencia()
				+ AnuenciaHome.separator + id_lote + AnuenciaHome.separator
				+ subCategoriaDocumentoRequerido.getDocumento().getTipo().getId();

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

			nombreArchivoUsuario = archivo.getOriginalFilename();

			// Calcula el tamaï¿½o de la extension
			lastIndexOf = nombreArchivoUsuario.lastIndexOf(".");

			// Se obtiene la extension
			extension = nombreArchivoUsuario.substring(lastIndexOf);

			nombreArchivo = nombreArchivoUsuario.replace(extension, "").replaceAll("[^\\dA-Za-z]", "")
					.replaceAll("[\\W]|_", "").replaceAll("[^a-zA-Z0-9]", "") + extension;

			Path rutaArchivo = Paths.get(rutaFisica).resolve(nombreArchivo).toAbsolutePath();
			// mï¿½todo para buscar el archivo anterior del cliente
			// SubCategoriaDocumento subCategoriaDocumento =
			// subCategoriaServiceImpl.getSubCategoriaDocumentos(id_lote, id_docRequerido,
			// nombreArchivo);
			// Objeto con observacion a solventar.

			// AnuenciaObservacionDto observacion = new
			// ObjectMapper().readValue(anuenciaObservacionDto,
			// AnuenciaObservacionDto.class);

			SubCategoriaDocumento subCategoriaDocumento = this.existeDocumento(anuenciaLoteDto, id_docRequerido,
					nombreArchivo);
			try {
				if (subCategoriaDocumento.getId() != null) {
					String nombreArchivoAnterior = subCategoriaDocumento.getDescripcion();

					if (nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
						nombreArchivoCopia = "1" + subCategoriaDocumento.getDescripcion();
						// nombreArchivoUsuarioCopia = "1" + subCategoriaDocumento.getNombre();

						rutaArchivoCopia = Paths.get(rutaFisica).resolve(nombreArchivoCopia).toAbsolutePath();

						// Path rutaArchivoAnterior =
						// Paths.get(rutaFisica).resolve(nombreArchivoAnterior).toAbsolutePath();
						// File archivoAnterior = rutaArchivoAnterior.toFile();

						/*
						 * if(observacion != null && observacion.getId() != null) { Boolean iguales =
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
						 * RuntimeException("No se encontraron cambios al archivo para solventar la observaciï¿½n revise por favor."
						 * ); } }
						 */

						// if(archivoAnterior.exists() && archivoAnterior.canRead()) {
						// archivoAnterior.delete();
						Files.copy(archivo.getInputStream(), rutaArchivoCopia);

						subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
						subCategoriaDocumentoDto.setDescripcion(nombreArchivoCopia);
						subCategoriaDocumentoDto.setRuta(rutaArchivoCopia.toString());
						subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
						subCategoriaDocumentoDto.setFecha(fechaDocumento);
						subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
						subCategoriaDocumentoDto.setNombre(nombreDocumento);
						subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);

						guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion,
								usuario);

						response.put("mensaje", "El Archivo se guardo correctamente");

						return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
						// }
					} else if (id_SubcategoriaDocumento > 0) {

						subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
						subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
						subCategoriaDocumentoDto.setDescripcion(nombreArchivoCopia);
						subCategoriaDocumentoDto.setRuta(rutaArchivoCopia != null ? rutaArchivoCopia.toString() : null);
						subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
						subCategoriaDocumentoDto.setFecha(fechaDocumento);
						subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
						subCategoriaDocumentoDto.setNombre(nombreDocumento);
						subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);

						guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion,
								usuario);

						response.put("mensaje", "El Archivo se actualizï¿½ correctamente");

						return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
					}

				} else {
					Files.copy(archivo.getInputStream(), rutaArchivo);
				}

			} catch (IOException e) {
				response.put("mensaje", "Error al subir el archivo");
				response.put("error", "Error al subir el archivo");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}

			if (subCategoriaDocumento.getId() != null) {
				// String nombreArchivoUsuarioCopia = subCategoriaDocumento.getNombre() + "1";
				// String nombreArchivoCopia = subCategoriaDocumento.getDescripcion() + "1";

				/*
				 * subCategoriaDocumentoDto.setId(subCategoriaDocumento.getId());
				 * subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
				 * subCategoriaDocumentoDto.setNombre(nombreArchivo);
				 * subCategoriaDocumentoDto.setRuta(rutaArchivo.toString());
				 * subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
				 * subCategoriaDocumentoDto.setDescripcion(subCategoriaDocumento.getDescripcion(
				 * ));
				 * 
				 * subCategoriaServiceImpl.guardarSubCategoriaDocumento(subCategoriaDocumentoDto
				 * );
				 * 
				 * response.put("mensaje", "El Archivo se Actualizo correctamente");
				 * 
				 * return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
				 */
			} else {

				subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
				subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
				subCategoriaDocumentoDto.setDescripcion(nombreArchivo);
				subCategoriaDocumentoDto.setRuta(rutaArchivo.toString());
				subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
				subCategoriaDocumentoDto.setFecha(fechaDocumento);
				subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
				subCategoriaDocumentoDto.setNombre(nombreDocumento);
				subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);
				subCategoriaDocumentoDto.setHashDocumento(hashDocumento);
				subCategoriaDocumentoDto.setNumeroCertificado(numeroCertificado);
				subCategoriaDocumentoDto.setSelloDigital(selloDigital);
				subCategoriaDocumentoDto.setNumeroCertificadoOficio(numeroCertificadoOficio);
				subCategoriaDocumentoDto.setSelloDigitalOficio(selloDigitalOficio);
				
				guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion, usuario);

				response.put("mensaje", "El Archivo se guardo correctamente");

				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
			}
			if (id_SubcategoriaDocumento > 0) {

				subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
				subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
				subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
				subCategoriaDocumentoDto.setFecha(fechaDocumento);
				subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
				subCategoriaDocumentoDto.setNombre(nombreDocumento);
				subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);

				guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion, usuario);

				response.put("mensaje", "El Archivo se actualizï¿½ correctamente");
			}
		}
		if (id_SubcategoriaDocumento > 0) {

			subCategoriaDocumentoDto.setIdAnuenciaLote(id_lote);
			subCategoriaDocumentoDto.setId(id_SubcategoriaDocumento > 0 ? id_SubcategoriaDocumento : null);
			subCategoriaDocumentoDto.setIdDocumentoRequerido(id_docRequerido);
			subCategoriaDocumentoDto.setFecha(fechaDocumento);
			subCategoriaDocumentoDto.setProveedor(proveedorDto.getId() > 0 ? proveedorDto : null);
			subCategoriaDocumentoDto.setNombre(nombreDocumento);
			subCategoriaDocumentoDto.setBorrado(Boolean.FALSE);

			guardarSubCategoriaDocumento(subCategoriaDocumentoDto, observacion, usuario);

			response.put("mensaje", "El Archivo se actualizï¿½ correctamente");
		}

		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);

	}

	private SubCategoriaDocumento existeDocumento(AnuenciaLoteDto anuenciaLoteDto, Long id_docRequerido,
			String descripcion) {

		SubCategoriaDocumento subCategoriaDocumentoRespuesta = new SubCategoriaDocumento();

		if (anuenciaLoteDto.getSubCategoria().getDocumentosRequeridos() != null
				&& anuenciaLoteDto.getSubCategoria().getDocumentosRequeridos().size() > 0) {
			anuenciaLoteDto.getSubCategoria().getDocumentosRequeridos().forEach(SubDocreq -> {
				if (SubDocreq.getId() == id_docRequerido) {
					if (SubDocreq.getSubCategoriaDocumentoDtos() != null
							&& SubDocreq.getSubCategoriaDocumentoDtos().size() > 0) {

						SubDocreq.getSubCategoriaDocumentoDtos().forEach(subCatDoc -> {
							SubCategoriaDocumento subCategoriaDocumento = getSubCategoriaDocumentos(anuenciaLoteDto.getId(), id_docRequerido, descripcion);
							if (subCategoriaDocumento != null) {
								subCategoriaDocumentoRespuesta.setId(subCategoriaDocumento.getId());
								// subCategoriaDocumentoRespuesta.setNombre(subCategoriaDocumento.getNombre());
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

}
