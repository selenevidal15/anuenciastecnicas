package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia.DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia.VISTOBUENO;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentosMapDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaLoteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoArticuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoProyectoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoSubCategoriaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoUnidadMedidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaDictamenVistoBuenoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UsuarioConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaLoteMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ArticuloMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.AnuenciaLoteService;

@Service("anuenciaLoteServiceImpl")
@Transactional(readOnly = true)
public class AnuenciaLoteServiceImpl implements AnuenciaLoteService {

	private AnuenciaLoteMapperImpl anuenciaLoteMapperImpl = new AnuenciaLoteMapperImpl();

	@Autowired
	private AnuenciaLoteRepository anuenciaLoteRepository;

	@Autowired
	private AnuenciaRepository anuenciaRepository;
	
	@Autowired
	private CatalogoProyectoRepository catalogoProyectoRepository;

	@Autowired
	private CatalogoPartidaRepository catalogoPartidaRepository;

	@Autowired
	private CatalogoCategoriaRepository catalogoCategoriaRepository;

	@Autowired
	private CatalogoSubCategoriaRepository catalogoSubCategoriaRepository;

	@Autowired
	private SubCategoriaDocumentoRepository subCategoriaDocumentoRepository;

	@Autowired
	private CatalogoUnidadMedidaRepository catalogoUnidadMedidaRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private UsuarioConCopiaRepository usuarioConCopiaRepository;
	
	@Autowired
	private AnuenciaObservacionRepository anuenciaObservacionRepository; 
			
	@Autowired
	private CatalogoArticuloRepository catalogoArticuloRepository;
	
	@Autowired
	private PlantillaDictamenVistoBuenoRepository plantillaDictamenVistoBuenoRepository;
	
	@Autowired
	private PlantillaOficioRepository plantillaOficioRepository;
	
	@Override
	@Transactional(readOnly = false)
	public AnuenciaLoteDto guardar(AnuenciaLoteDto anuenciaLoteDto) {
		Optional<CatalogoProyectos> proyecto = null;
		Optional<CatalogoPartidas> partida = null;
		Optional<CatalogoArticulos> articulo = null;
		
		Optional<Anuencia> anuencia = anuenciaRepository.findById(anuenciaLoteDto.getIdAnuencia());
		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia -> " + anuenciaLoteDto.getIdAnuencia());
		}
		
		if(anuenciaLoteDto.getProyecto() != null) {
			proyecto = catalogoProyectoRepository
					.findById(anuenciaLoteDto.getProyecto().getId());
			
			if (!proyecto.isPresent()) {
				throw new RuntimeException(
						"No se encontró el proyecto -> " + anuenciaLoteDto.getProyecto().getCodigo());
			}
		}
		
		if(anuenciaLoteDto.getPartida() != null) {
			partida = catalogoPartidaRepository
					.findById(anuenciaLoteDto.getPartida().getId());
			
			if (!partida.isPresent()) {
				throw new RuntimeException(
						"No se encontró la partida -> " + anuenciaLoteDto.getPartida().getCodigo());
			}
		}        
		
		
		if (!anuencia.get().getCatalogoEntidade().getEbsOracle().equalsIgnoreCase("N")) {
			//no todos los lotes tendran articulo
			 articulo = catalogoArticuloRepository
					.findById(anuenciaLoteDto.getArticulo().getId());
			if (!articulo.isPresent()) {
				throw new RuntimeException(
						"No se encontró el articulo -> " + anuenciaLoteDto.getArticulo().getNombreArticulo());
			}
		}
		
		Optional<CatalogoCategorias> categoria = catalogoCategoriaRepository
				.findById(anuenciaLoteDto.getCategoria().getId());
		if (!categoria.isPresent()) {
			throw new RuntimeException(
					"No se encontró la categoria -> " + anuenciaLoteDto.getCategoria().getDescripcion());
		}

		Optional<CatalogoSubCategorias> subCategoria = catalogoSubCategoriaRepository
				.findById(anuenciaLoteDto.getSubCategoria().getId());
		if (!subCategoria.isPresent()) {
			throw new RuntimeException(
					"No se encontró la subCategoria -> " + anuenciaLoteDto.getSubCategoria().getDescripcion());
		}

		Optional<CatalogoUnidadMedida> unidadMedida = catalogoUnidadMedidaRepository
				.findById(anuenciaLoteDto.getUnidadMedidaDto().getId());
		if (!unidadMedida.isPresent()) {
			throw new RuntimeException(
					"No se encontró la unidad de medida -> " + anuenciaLoteDto.getUnidadMedidaDto().getCodigo());
		}	
		
		if (anuenciaLoteDto.getDescripcionLote().equals("")) {
			anuenciaLoteDto.setDescripcionLote("<p></p>");
		}
				
		AnuenciaLote anuenciaLote = anuenciaLoteMapperImpl.populateAnuenciaLote(anuenciaLoteDto, anuencia.get(),
				categoria.get(), subCategoria.get(), unidadMedida.get(), proyecto != null ? proyecto.get() : null , 
				partida != null ? partida.get(): null, articulo != null ? articulo.get(): null);

		anuenciaLoteRepository.save(anuenciaLote);
		
		this.recalculoTotalAnuencia(anuencia.get().getId(), anuenciaLote, null);

		AnuenciaLoteDto anuenciaLoteResult = anuenciaLoteMapperImpl.mapAnuenciaLote(anuenciaLote, null);

		return anuenciaLoteResult;
	}

	@Override
	@Transactional(readOnly = false)
	public AnuenciaLoteDto actualizar(long id_anuencia_lote, AnuenciaLoteDto anuenciaLoteDto) {
		Optional<CatalogoPartidas> partida = null;
		Optional<CatalogoProyectos> proyecto = null;
		Optional<CatalogoArticulos> articulo = null;
		Optional<Anuencia> anuencia = anuenciaRepository.findById(anuenciaLoteDto.getIdAnuencia());
		
		
		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia -> " + anuenciaLoteDto.getIdAnuencia());
		}
		
		if(anuenciaLoteDto.getProyecto() != null) {
			proyecto = catalogoProyectoRepository.findById(anuenciaLoteDto.getProyecto().getId());
			
			if (!proyecto.isPresent()) {
				throw new RuntimeException(
						"No se encontró el proyecto -> " + anuenciaLoteDto.getProyecto().getCodigo());
			}
		}
		

		if(anuenciaLoteDto.getPartida() != null) {
			partida = catalogoPartidaRepository.findById(anuenciaLoteDto.getPartida().getId());
			
			if (!partida.isPresent()) {
				throw new RuntimeException(
						"No se encontró la partida -> " + anuenciaLoteDto.getPartida().getCodigo());
			}
		}
		
		if (!anuencia.get().getCatalogoEntidade().getEbsOracle().equalsIgnoreCase("N")) {
			//no todos los lotes tendran articulo
			articulo = catalogoArticuloRepository
					.findById(anuenciaLoteDto.getArticulo().getId());
			if (!articulo.isPresent()) {
				throw new RuntimeException(
						"No se encontró el articulo -> " + anuenciaLoteDto.getArticulo().getNombreArticulo());
			}
		}

		Optional<CatalogoCategorias> categoria = catalogoCategoriaRepository
				.findById(anuenciaLoteDto.getCategoria().getId());
		if (!categoria.isPresent()) {
			throw new RuntimeException(
					"No se encontró la categoria -> " + anuenciaLoteDto.getCategoria().getDescripcion());
		}

		Optional<CatalogoSubCategorias> subCategoria = catalogoSubCategoriaRepository
				.findById(anuenciaLoteDto.getSubCategoria().getId());
		if (!subCategoria.isPresent()) {
			throw new RuntimeException(
					"No se encontró el recurso -> " + anuenciaLoteDto.getSubCategoria().getDescripcion());
		}

		Optional<CatalogoUnidadMedida> unidadMedida = catalogoUnidadMedidaRepository
				.findById(anuenciaLoteDto.getUnidadMedidaDto().getId());
		if (!unidadMedida.isPresent()) {
			throw new RuntimeException(
					"No se encontró la unidad de medida -> " + anuenciaLoteDto.getUnidadMedidaDto().getCodigo());
		}

		Optional<AnuenciaLote> anuenciaLoteUpate = anuenciaLoteRepository.findById(id_anuencia_lote);

		if (!anuenciaLoteUpate.isPresent()) {
			throw new RuntimeException("No se encontró el lote -> " + anuenciaLoteDto.getId());
		}
		
		if (anuenciaLoteDto.getDescripcionLote().equals("")) {
			anuenciaLoteDto.setDescripcionLote("<p></p>");
		}
				
		AnuenciaLote anuenciaLote = anuenciaLoteMapperImpl.populateAnuenciaLote(anuenciaLoteDto, anuencia.get(),
				categoria.get(), subCategoria.get(), unidadMedida.get(),proyecto != null ? proyecto.get():null , 
				partida != null ? partida.get():null, articulo != null ? articulo.get():null);

		anuenciaLoteRepository.save(anuenciaLote);
		
		this.recalculoTotalAnuencia(anuencia.get().getId(), null, null);

		AnuenciaLoteDto anuenciaLoteResult = anuenciaLoteMapperImpl.mapAnuenciaLote(anuenciaLote, null);

		return anuenciaLoteResult;
	}

	@Override
	public AnuenciaLoteDto getById(long id) {
		List<AnuenciaDocumentosMapDto> recursoDocumentosMap = new ArrayList<AnuenciaDocumentosMapDto>();
		// TODO Auto-generated method stub
		Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository.findById(id);

		if (!anuenciaLote.isPresent()) {
			throw new RuntimeException("No se encontró el lote => " + id);
		}

		if (!anuenciaLote.get().getSubCategoria().getDocumentosRequeridos().isEmpty()
				&& anuenciaLote.get().getSubCategoria().getDocumentosRequeridos().size() > 0) {

			anuenciaLote.get().getSubCategoria().getDocumentosRequeridos().forEach(docRequerido -> {
				List<SubCategoriaDocumento> listSubCateDocSave = new ArrayList<SubCategoriaDocumento>();
				
				SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();
				subCategoriaDocumentoRequerido.setId(docRequerido.getId());
				subCategoriaDocumentoRequerido.setActivo(Boolean.TRUE);

				SubCategoriaDocumento subCategoriaDocumento = new SubCategoriaDocumento();
				subCategoriaDocumento.setAnuenciaLote(anuenciaLote.get());
				subCategoriaDocumento.setSubCategoriaDocumentoRequerido(subCategoriaDocumentoRequerido);
				subCategoriaDocumento.setBorrado(Boolean.FALSE);

				listSubCateDocSave = subCategoriaDocumentoRepository.findAll(Example.of(subCategoriaDocumento));

				if (!listSubCateDocSave.isEmpty() && listSubCateDocSave.size() > 0) {
					AnuenciaDocumentosMapDto anuenciaDocumentosMapDto = new AnuenciaDocumentosMapDto();
					anuenciaDocumentosMapDto.setSubCategoriaDocumentos(listSubCateDocSave);
					anuenciaDocumentosMapDto.setSubCategoriaDocumentoRequerido(listSubCateDocSave.get(0).getSubCategoriaDocumentoRequerido());
					
					recursoDocumentosMap.add(anuenciaDocumentosMapDto);
				} else {
					
					if(docRequerido.getActivo() == true) {
					AnuenciaDocumentosMapDto anuenciaDocumentosMapDto = new AnuenciaDocumentosMapDto();
					anuenciaDocumentosMapDto.setSubCategoriaDocumentoRequerido(docRequerido);
					
					recursoDocumentosMap.add(anuenciaDocumentosMapDto);
					}
				}

			});
		}

		return anuenciaLoteMapperImpl.mapAnuenciaLote(anuenciaLote.get(), recursoDocumentosMap);
	}

	@Override
	public List<AnuenciaLoteDto> getByAnuencia(long id_anuencia) {
		if (StringUtils.isEmpty(id_anuencia)) {
			throw new RuntimeException("No se obtuvo el id de la anuencia para poder obtener sus documentos.");
		}

		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(id_anuencia);

		if (!anuenciaConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la consulta de la anuencia.");
		}

		List<AnuenciaLote> anuenciaLotes = anuenciaLoteRepository.findByAnuencia(anuenciaConsulta.get());

		return anuenciaLoteMapperImpl.mapListaAnuenciaLote(anuenciaLotes);
	}

	
	@Override
	public List<AnuenciaLoteDto> getLotesByIdAnuencia(long id_anuencia) {
		if (StringUtils.isEmpty(id_anuencia))
			throw new RuntimeException("No se obtuvo el id de la anuencia para poder obtener sus documentos.");
		
		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(id_anuencia);
		
		if (!anuenciaConsulta.isPresent())
			throw new RuntimeException("No se obtuvo la consulta de la anuencia.");
		
		List<AnuenciaLote> anuenciaLotes = anuenciaLoteRepository.findByAnuencia(anuenciaConsulta.get());
		List<AnuenciaLoteDto> listaAnuenciaLotes = new ArrayList<AnuenciaLoteDto>();
		
		anuenciaLotes.forEach(anuenciaLote -> {
			List<AnuenciaDocumentosMapDto> listaAnuenciaDocumentosMapDto = new ArrayList<AnuenciaDocumentosMapDto>();
			
			if (!anuenciaLote.getSubCategoria().getDocumentosRequeridos().isEmpty()
				&& anuenciaLote.getSubCategoria().getDocumentosRequeridos().size() > 0) {

				anuenciaLote.getSubCategoria().getDocumentosRequeridos().forEach(documentoRequerido -> {
					List<SubCategoriaDocumento> listaSubCategoriaDocumento = new ArrayList<SubCategoriaDocumento>();
					
					SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();
					subCategoriaDocumentoRequerido.setId(documentoRequerido.getId());
					subCategoriaDocumentoRequerido.setActivo(Boolean.TRUE);

					SubCategoriaDocumento subCategoriaDocumento = new SubCategoriaDocumento();
					subCategoriaDocumento.setAnuenciaLote(anuenciaLote);
					subCategoriaDocumento.setSubCategoriaDocumentoRequerido(subCategoriaDocumentoRequerido);
					subCategoriaDocumento.setBorrado(Boolean.FALSE);

					//listaSubCategoriaDocumento = subCategoriaDocumentoRepository.findAll(Example.of(subCategoriaDocumento));
					listaSubCategoriaDocumento = subCategoriaDocumentoRepository.findByAnuenciaLoteAndSubCategoriaDocumentoRequeridoAndBorrado(anuenciaLote,subCategoriaDocumentoRequerido, false);					
					if (!listaSubCategoriaDocumento.isEmpty() && listaSubCategoriaDocumento.size() > 0) {
						AnuenciaDocumentosMapDto anuenciaDocumentosMapDto = new AnuenciaDocumentosMapDto();						
						anuenciaDocumentosMapDto.setSubCategoriaDocumentos(listaSubCategoriaDocumento);
						anuenciaDocumentosMapDto.setSubCategoriaDocumentoRequerido(listaSubCategoriaDocumento.get(0).getSubCategoriaDocumentoRequerido());
						
						listaAnuenciaDocumentosMapDto.add(anuenciaDocumentosMapDto);
					} else {						
						if(documentoRequerido.getActivo() == true) {
							AnuenciaDocumentosMapDto anuenciaDocumentosMapDto = new AnuenciaDocumentosMapDto();
							anuenciaDocumentosMapDto.setSubCategoriaDocumentoRequerido(documentoRequerido);
							
							listaAnuenciaDocumentosMapDto.add(anuenciaDocumentosMapDto);
						}
					}
				});
			}
			
			listaAnuenciaLotes.add(anuenciaLoteMapperImpl.mapAnuenciaLote(anuenciaLote, listaAnuenciaDocumentosMapDto));
		});
		
		return listaAnuenciaLotes;
	}
	
	@Override
	@Transactional(readOnly = false)
	public void eliminar(long id_anuencia_lote) {
		// TODO Auto-generated method stub
		List<AnuenciaObservacion> observaciones = new ArrayList<>();
		List<SubCategoriaDocumento> documentos = new ArrayList<>();
		
		Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository.findById(id_anuencia_lote);

		if (!anuenciaLote.isPresent()) {
			throw new RuntimeException("No se encontró el lote => " + id_anuencia_lote);
		}
		
		//Se buscan y elimina todas las observaciones del lote
		AnuenciaObservacion anuenciaObservacionDelete = new AnuenciaObservacion();
		anuenciaObservacionDelete.setAnuencia(anuenciaLote.get().getAnuencia());
		anuenciaObservacionDelete.setAnuenciaLote(anuenciaLote.get());
		
		observaciones = anuenciaObservacionRepository.findAll(Example.of(anuenciaObservacionDelete));
		
		if(observaciones != null  && observaciones.size() > 0) {
			
			anuenciaObservacionRepository.deleteAll(observaciones);
		}
		
		//Se busca y se eliminan todos sus documentos
		
		SubCategoriaDocumento subCategoriaDocumento = new SubCategoriaDocumento();
		subCategoriaDocumento.setAnuenciaLote(anuenciaLote.get());

		documentos = subCategoriaDocumentoRepository.findAll(Example.of(subCategoriaDocumento));
		
		if(documentos != null  && documentos.size() > 0) {
			
			documentos.forEach(subcategoria_doc -> {
				
				//se eliminan las observaciones de las subcategoria_documento
				AnuenciaObservacion documento_Observacion = new AnuenciaObservacion();
				documento_Observacion.setAnuencia(anuenciaLote.get().getAnuencia());
				documento_Observacion.setSubCatDocumento(subcategoria_doc);
				
				List<AnuenciaObservacion> observacionesSub_documento = anuenciaObservacionRepository.findAll(Example.of(documento_Observacion));
				
				if(observacionesSub_documento != null  && observacionesSub_documento.size() > 0) {
					
					anuenciaObservacionRepository.deleteAll(observacionesSub_documento);
				}
			});
			
			
			subCategoriaDocumentoRepository.deleteAll(documentos);
		}
		
		//Se elimina el lote
		anuenciaLoteRepository.delete(anuenciaLote.get());
		
		this.recalculoTotalAnuencia(anuenciaLote.get().getAnuencia().getId(), null, anuenciaLote.get());
	}

	@Override
	@Transactional
	public boolean move(long idAnuencia, long idLote, String direccion) {
		// TODO Auto-generated method stub
		Optional<AnuenciaLote> loteCambio = null;
		Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository.findById(idLote);
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);
		Long numeroLote;
		Long numeroCambio;
		
		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia => " + idAnuencia);
		}
		
		if (!anuenciaLote.isPresent()) {
			throw new RuntimeException("No se encontró el lote => " + idLote);
		}
		
		if(AnuenciaLote.ARRIBA.equals(direccion)) {
			loteCambio = anuenciaLoteRepository.findByAnuenciaAndNumeroLote(anuencia.get(), anuenciaLote.get().getNumeroLote() - 1);	
		}else if(AnuenciaLote.ABAJO.equals(direccion)) {
			loteCambio = anuenciaLoteRepository.findByAnuenciaAndNumeroLote(anuencia.get(), anuenciaLote.get().getNumeroLote() + 1);
		}
		
		if (!loteCambio.isPresent()) {
			throw new RuntimeException("No se encontró el lote cambio");
		}
		
		numeroLote = anuenciaLote.get().getNumeroLote();
		numeroCambio = loteCambio.get().getNumeroLote();
		
		anuenciaLote.get().setNumeroLote(numeroCambio);
		loteCambio.get().setNumeroLote(numeroLote);
		
		anuenciaLoteRepository.save(anuenciaLote.get());
		anuenciaLoteRepository.save(loteCambio.get());
		
		return true;
	}

	@Override
	@Transactional
	public boolean moveTo(long idAnuencia, long idLote, long numeroHasta, String direccion) {
		// TODO Auto-generated method stub
		Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository.findById(idLote);
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);
		long iterador;
		
		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia => " + idAnuencia);
		}
		
		if (!anuenciaLote.isPresent()) {
			throw new RuntimeException("No se encontró el lote => " + idLote);
		}
		
		iterador = anuenciaLote.get().getNumeroLote();
		
		while(iterador != numeroHasta) {
			move(idAnuencia, idLote, direccion);
			
			if(AnuenciaLote.ARRIBA.equals(direccion)) {
				iterador--;
			}else if(AnuenciaLote.ABAJO.equals(direccion)) {
				iterador++;
			}
		}

		return true;
	}
	

	@Override
	public void recalculoTotalAnuencia(Long idAnuencia, AnuenciaLote anuenciaLoteSave, AnuenciaLote anuenciaLoteDelete) {
		
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);
		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia -> " + idAnuencia);
		}
		
		if(anuenciaLoteSave!= null) {
			anuencia.get().getLotes().add(anuenciaLoteSave);
		}
		
		if(anuenciaLoteDelete!= null) {
			anuencia.get().getLotes().remove(anuenciaLoteDelete);
		}
		
		Anuencia anuenciaConsulta = anuencia.get();
		
		anuenciaConsulta.setCantidadLotesAnuencia(0);
		anuenciaConsulta.setMontoTotalAnuencia(BigDecimal.ZERO);

		anuenciaConsulta.getLotes().forEach(lote -> {
			if (lote.getActivo().equals(true)) {
				anuenciaConsulta.setCantidadLotesAnuencia(anuenciaConsulta.getCantidadLotesAnuencia() + 1);
				anuenciaConsulta.setMontoTotalAnuencia(anuenciaConsulta.getMontoTotalAnuencia().add(lote.getMonto()));
			}
		});
		
//		---------------------------------------------------------------------------------------------------------
//		CAMBIO
		String strDictamenPlantilla = getDictamenPlantillaCompraContratacion(anuenciaConsulta);
		String strOficioPlantilla = getOficioPlantillaAdquisicionContratacion(anuenciaConsulta);
		if (anuenciaConsulta.getTipoAnuencia().getCodigo().equals(DICTAMEN)) {
			anuenciaConsulta.setDictamenPlantillaDictamen(strDictamenPlantilla);
			anuenciaConsulta.setContenidoPlantillaOficioDictamen(strOficioPlantilla);
		} else if (anuenciaConsulta.getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {
			anuenciaConsulta.setDictamenPlantillaVistoBueno(strDictamenPlantilla);
			anuenciaConsulta.setContenidoPlantillaOficioVistoBueno(strOficioPlantilla);
		}
//		---------------------------------------------------------------------------------------------------------
		
		anuenciaRepository.save(anuenciaConsulta);
	}
	
	//Permite validar que la subcategoria tenga su documento requerido cargado.
		@Override
		public boolean validarDocLote(long idAnuencia) {
			Map<String, Object> validacion = new HashMap<String, Object>();
			boolean bandera = true;
			
			Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);
			
			if (!anuencia.isPresent()) {
				throw new RuntimeException("No se encontró la anuencia  => " + idAnuencia);
			}
			
			//Optional<AnuenciaLote> anuenciaLote = anuenciaLoteRepository.findById(id);

			/*if (!anuenciaLote.isPresent()) {
				throw new RuntimeException("No se encontró el lote => " + id);
			}*/

			anuencia.get().getLotes().forEach( lote->{
				if (!lote.getSubCategoria().getDocumentosRequeridos().isEmpty()
						&& lote.getSubCategoria().getDocumentosRequeridos().size() > 0) {

					lote.getSubCategoria().getDocumentosRequeridos().forEach(docRequerido -> {
						
						if(!docRequerido.getOpcional() && docRequerido.getActivo()) {
							List<SubCategoriaDocumento> listSubCateDocSave = new ArrayList<SubCategoriaDocumento>();
							
							SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido = new SubCategoriaDocumentoRequerido();
							subCategoriaDocumentoRequerido.setId(docRequerido.getId());

							SubCategoriaDocumento subCategoriaDocumento = new SubCategoriaDocumento();
							subCategoriaDocumento.setAnuenciaLote(lote);
							subCategoriaDocumento.setSubCategoriaDocumentoRequerido(subCategoriaDocumentoRequerido);
							subCategoriaDocumento.setBorrado(Boolean.FALSE);

							listSubCateDocSave = subCategoriaDocumentoRepository.findAll(Example.of(subCategoriaDocumento));
							
							if (listSubCateDocSave == null || listSubCateDocSave.size() <= 0) {
								validacion.put("bandera", false);
							}
						}
					});
				}
			});
			
			if(!validacion.isEmpty()) {
				
				bandera = (Boolean) validacion.get("bandera");
			}
			
			return bandera;
		}
		
		@Override
		public boolean validarConCopia(String usuario) {
			Boolean tieneConCopia = false;
			
			User user = userRepository.findByUsuario(usuario);
			

			List<UsuarioConCopia> listaConsulta = usuarioConCopiaRepository.findByUsuario(user);
			
			if (!CollectionUtils.isEmpty(listaConsulta)) {
				tieneConCopia = true;
			}
			
			return tieneConCopia;
		}
		
		public String getDictamenPlantillaCompraContratacion(Anuencia anuencia) {
			String strTipo = anuencia.getTipoAnuencia().getCodigo();
			String strDictamenPlantilla = "";
			String strCadena = "compra";
			String strCadena2 = "adquisición";
			List<AnuenciaLote> lotes = anuenciaLoteRepository.findByAnuencia(anuencia);
			
			boolean hayLote = false;
			if (!lotes.isEmpty()) {
				hayLote = true;
				String strCodigo = lotes.get(0).getPartida().getCodigo();
				//System.out.println("strCodigo:"+strCodigo);
				//System.out.println("lote:numero:"+lotes.get(0).getNumeroLote());
				if (!strCodigo.isEmpty())
					if (String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("3")) {						
						strCadena = "contratación";
						strCadena2 = "contratación";
					}
			}
			
			if (strTipo.equals(DICTAMEN)) {
				if (anuencia.getDictamenPlantillaDictamen() != null) {
					Optional<PlantillaDictamenVistoBueno> plantillaDictamen = plantillaDictamenVistoBuenoRepository.findByTipo(DICTAMEN);
//					-------------------------------------------------------------------------------------------
//					V1: EDITA EL VALOR DEL DICTAMEN DE LA ANUENCIA
//					strDictamenPlantilla = anuencia.getDictamenPlantillaDictamen().replace("$F{COMPRACONTRATACION}", strCadena);
//					V2: EDITA EL VALOR DEL DICTAMEN DE LA PLANTILLA
					strDictamenPlantilla = hayLote 
						? plantillaDictamen.get().getDictamen().replace("$F{COMPRACONTRATACION}", strCadena).replace("$F{ADQUISICIONCONTRATACION}", strCadena2)
						: plantillaDictamen.get().getDictamen();
							
//					-------------------------------------------------------------------------------------------
				}
			} else if (strTipo.equals(VISTOBUENO)) {
				if (anuencia.getDictamenPlantillaVistoBueno() != null) {
					Optional<PlantillaDictamenVistoBueno> plantillaVistoBueno = plantillaDictamenVistoBuenoRepository.findByTipo(VISTOBUENO);
//					-------------------------------------------------------------------------------------------
//					V1: EDITA EL VALOR DEL DICTAMEN DE LA ANUENCIA
//					strDictamenPlantilla = anuencia.getDictamenPlantillaVistoBueno().replace("$F{COMPRACONTRATACION}", strCadena);
//					V2: EDITA EL VALOR DEL DICTAMEN DE LA PLANTILLA
					strDictamenPlantilla = hayLote 
						? plantillaVistoBueno.get().getDictamen().replace("$F{COMPRACONTRATACION}", strCadena).replace("$F{ADQUISICIONCONTRATACION}", strCadena2)
						: plantillaVistoBueno.get().getDictamen();
//					-------------------------------------------------------------------------------------------
				}
			}
			
			return strDictamenPlantilla;
		}
		
		public String getOficioPlantillaAdquisicionContratacion(Anuencia anuencia) {
			String strTipo = anuencia.getTipoAnuencia().getCodigo();			
			String strOficioPlantilla = "";			
			String strCadenaOficio = "adquisición";
			List<AnuenciaLote> lotes = anuenciaLoteRepository.findByAnuencia(anuencia);
			
			boolean hayLote = false;
			if (!lotes.isEmpty()) {
				hayLote = true;
				String strCodigo = lotes.get(0).getPartida().getCodigo();
				if (!strCodigo.isEmpty())
					if (String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("3")) {						
						strCadenaOficio = "contratación";
					}
			}
			
			if (strTipo.equals(DICTAMEN)) {				
				if (anuencia.getContenidoPlantillaOficioDictamen() != null) {
					Optional<PlantillaOficio> plantillaOficio = plantillaOficioRepository.//findByTipo(DICTAMEN);
							findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(new Date(), DICTAMEN, Boolean.TRUE);
					strOficioPlantilla = hayLote
						? plantillaOficio.get().getContenidoPlantilla().replace("$F{ADQUISICIONCONTRATACION}",strCadenaOficio)
						: plantillaOficio.get().getContenidoPlantilla();
				}
			} else if (strTipo.equals(VISTOBUENO)) {				
				if (anuencia.getContenidoPlantillaOficioVistoBueno() != null) {
					Optional<PlantillaOficio> plantillaOficioVistoBueno = plantillaOficioRepository.//findByTipo(VISTOBUENO);
							findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(new Date(), VISTOBUENO, Boolean.TRUE);
					strOficioPlantilla = hayLote 
						? plantillaOficioVistoBueno.get().getContenidoPlantilla().replace("$F{ADQUISICIONCONTRATACION}", strCadenaOficio)
						: plantillaOficioVistoBueno.get().getContenidoPlantilla();
				}
			}
			
			return strOficioPlantilla;
		}
}
