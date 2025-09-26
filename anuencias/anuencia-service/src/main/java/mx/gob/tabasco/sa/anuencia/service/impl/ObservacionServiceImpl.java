package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.Anuencia.ENTIDAD_ANUENCIA;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento.ANUENCIA_DOCUMENTO;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote.ENTIDAD_ANUENCIA_LOTE;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_ACTUALIZAR;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_ELIMINAR;
import static mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion.EVENTO_NUEVO;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.CON_OBSERVACIONES;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.OBSERVACION_SOLVENTADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.ENVIADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.REGISTRADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.REVISADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.SOLVENTADA;
import static mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento.ENTIDAD_SUBCATEGORIA_DOCUMENTO;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion.TIPO_AGREGO_DOCUMENTO;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion.TIPO_ELIMINO_DOCUMENTO;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion.TIPO_MODIFICO_DATO;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocSolventaObserDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteSolventaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionPaqueteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaObservacionSolventaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.PaqueteModuloObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCatDocSolventaObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoObservacionDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacionPaquete;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.Tabla;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;
import mx.gob.tabasco.sa.anuencia.data.model.TipoObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaLoteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionPaqueteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EstatusAnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EstatusObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TablaColumnaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TablaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaObservacionMapperImpl;
import mx.gob.tabasco.sa.anuencia.mapper.impl.TablaColumnaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.ObservacionService;

/**
 * Capa de servicio para del proceso de observacion.
 * 
 * @author cmaig
 */
@Service("observacionServiceImpl")
@Transactional(readOnly = true)
public class ObservacionServiceImpl implements ObservacionService {
	private static Logger logger = LoggerFactory.getLogger(ObservacionServiceImpl.class);

	@Autowired
	private AnuenciaObservacionRepository anuenciaObservacionRepository;

	@Autowired
	private TablaRepository tablaRepository;

	@Autowired
	private TablaColumnaRepository tablaColumnaRepository;

	@Autowired
	private AnuenciaRepository anuenciaRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AnuenciaLoteRepository anuenciaLoteRepository;

	@Autowired
	private AnuenciaDocumentoRepository anuenciaDocumentoRepository;

	@Autowired
	private SubCategoriaDocumentoRepository categoriaDocumentoRepository;

	@Autowired
	private EstatusObservacionRepository estatusObservacionRepository;

	@Autowired
	private AnuenciaObservacionPaqueteRepository paqueteRepository;

	@Autowired
	private EstatusAnuenciaRepository anuenciaEstatusRepository;

	@Autowired
	private TipoObservacionRepository tipoObservacionRepository;

	private TablaColumnaMapperImpl tablaColumnaMapperImpl = new TablaColumnaMapperImpl();

	private AnuenciaObservacionMapperImpl anuenciaObservacionMapperImpl = new AnuenciaObservacionMapperImpl();

	@Autowired
	private AnuenciaServiceImpl anuenciaServiceImpl = new AnuenciaServiceImpl();

	@Autowired
	private AnuenciaLoteServiceImpl loteServiceImpl = new AnuenciaLoteServiceImpl();

	@Autowired
	private ProcesoServiceImpl procesoService = new ProcesoServiceImpl();

	/**
	 * @param anuenciaObservacionDto-
	 *            Objeto DTO para realizar la operacion de guardado en BD.
	 * @return anuenciaObservacionDto .Objeto DTO que se guardado en BD.
	 */
	@Override
	@Transactional
	public AnuenciaObservacionDto guardarAnuenciaObservacion(ObservacionDto observacionDto) throws Exception {

		try {
			AnuenciaObservacionPaquete paqueteValidar = null;
			/**
			 * Validacion de existencia de paquete de observacion para una anuencia.
			 */

			paqueteValidar = this.validaExistenciaPaquete(observacionDto.getObservacionPaquete().getIdAnuencia());

			if (paqueteValidar == null) {
				/**
				 * Guardado del paquete de observacion.
				 */
				paqueteValidar = paqueteRepository
						.save(this.convertEntityPaqueteObservacion(observacionDto.getObservacionPaquete()));

				logger.info("Generacion Paquete Observacion {} por el usuario {}:", paqueteValidar.getId(),
						paqueteValidar.getUsuarioRegistro().getUsuario());
			}

			/**
			 * Guardado de la entidad de observacion.
			 */
			AnuenciaObservacion AnuenciaObservacionSave = anuenciaObservacionRepository
					.save(this.convertEntityObservacion(observacionDto.getAnuenciaObservacion(), paqueteValidar));

			logger.info("Generacion de Observacion {} por el usuario {}:", AnuenciaObservacionSave.getId(),
					observacionDto.getAnuenciaObservacion().getUsuarioRegistro());

			return anuenciaObservacionMapperImpl.mapAnuenciaObservacion(AnuenciaObservacionSave);

		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());

			throw new RuntimeException(e.getMessage());
		}
	}

	/**
	 * @param anuenciaObservacionDto-
	 *            Objeto a procesar la actualizacion.
	 * @return anuenciaObservacionDto- Objeto con su respectiva actualizacion.
	 */
	@Override
	@Transactional
	public AnuenciaObservacionDto actualizarAnuenciaObservacion(AnuenciaObservacionDto anuenciaObservacionDto,
			long idObservacion) throws Exception {
		try {
			/**
			 * Consulta por id de la anuencia observacion para corroborar si encuentra en BD
			 * el registro a actualizar.
			 */
			Optional<AnuenciaObservacion> consultaAnuenciaObservacion = anuenciaObservacionRepository
					.findById(idObservacion);

			if (!consultaAnuenciaObservacion.isPresent()) {
				throw new RuntimeException("No se obtuvo la anuencia Observacion el id: " + idObservacion);
			}

			AnuenciaObservacion AnuenciaObservacionResponse = anuenciaObservacionRepository
					.save(this.convertEntityObservacion(anuenciaObservacionDto,
							consultaAnuenciaObservacion.get().getAnuenciaObservacionPaquete()));

			return anuenciaObservacionMapperImpl.mapAnuenciaObservacion(AnuenciaObservacionResponse);
		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());

			throw new RuntimeException(e.getMessage());
		}

	}

	/**
	 * @param idObservacion-id
	 *            de la anuencia observacion que se va a eliminar.
	 * @return AnuenciaObservacionDto- objeto que se elimino de la base de datos
	 *         segun el parametro recibido.
	 */

	@Override
	@Transactional
	public AnuenciaObservacionDto eliminarAnuenciaObservacion(Long idPaquete, Long idObservacion) throws Exception {

		try {
			/**
			 * Consulta por id de la anuencia observacion para corroborar si encuentra en BD
			 * el registro a actualizar.
			 */

			int countObservacionPaquete = anuenciaObservacionRepository.countObservacionesPaquete(idPaquete);
			Optional<AnuenciaObservacionPaquete> paquete = paqueteRepository.findById(idPaquete);

			Optional<AnuenciaObservacion> consultaAnuenciaObservacionDelete = anuenciaObservacionRepository
					.findById(idObservacion);

			if (!consultaAnuenciaObservacionDelete.isPresent()) {
				throw new RuntimeException("No se obtuvo la anuencia Observacion con id: " + idObservacion);
			}

			if (countObservacionPaquete == 1) {
				anuenciaObservacionRepository.delete(consultaAnuenciaObservacionDelete.get());
				paqueteRepository.delete(paquete.get());
			} else {
				anuenciaObservacionRepository.delete(consultaAnuenciaObservacionDelete.get());
			}

			return anuenciaObservacionMapperImpl.mapAnuenciaObservacion(consultaAnuenciaObservacionDelete.get());

		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());

			throw new RuntimeException(e.getMessage());
		}
	}

	/**
	 * @param codigoEntidad-Observacion de la entidad configurada.
	 * @param Columna-parametro para saber si esta configurada la columna a observar.
	 * @param idEntidadGenerica-id de la entidad generica para saber si tiene dada de alta un registro en anuencai observacion.
	 * @return ObservacionDto- obsjeto que contiene la anuencia observacion columna a observar.
	 */
	@Override
	public ObservacionDto getColumnObservar(String codigoEntidad, String columna, Long idEntidadGenerica)
			throws Exception {
		Optional<TablaColumna> tablaColumna = null;
		Optional<AnuenciaObservacion> observacionColumn = null;
		Optional<AnuenciaDocumento> anuenciaDoc = null;

		ObservacionDto objObservacionDto = new ObservacionDto();

		if (StringUtils.isEmpty(codigoEntidad)) {
			throw new RuntimeException("No se obtuvo el codigo de la entidad para obtener las columnas para observar.");
		}

		/**
		 * Proceso de busqueda de las columnas configuradas para observacion.
		 */

		Optional<Tabla> tablaEntidad = tablaRepository.findByCodigo(codigoEntidad);

		if (!tablaEntidad.isPresent()) {
			throw new RuntimeException("No se obtuvo el objeto Tabla con el codigo: " + codigoEntidad);
		}

		tablaColumna = tablaColumnaRepository.findByTablaAndColumna(tablaEntidad.get(), columna);

		if (!tablaColumna.isPresent()) {
			throw new RuntimeException("No se obtuvo la configuracion de la Tabla: {" + codigoEntidad + "} y columna: {"
					+ columna + "} para poder observar.");
		}

		if (codigoEntidad.equals(ENTIDAD_ANUENCIA)) {
			observacionColumn = anuenciaObservacionRepository.obtenerAnuenciaObservacionColumn(
					tablaColumna.get().getId(), idEntidadGenerica, null, null, null, null);

		} else if (codigoEntidad.equals(ENTIDAD_ANUENCIA_LOTE)) {
			observacionColumn = anuenciaObservacionRepository.obtenerAnuenciaObservacionColumn(
					tablaColumna.get().getId(), null, idEntidadGenerica, null, null, null);

		} else if (codigoEntidad.equals(ANUENCIA_DOCUMENTO)) {
			observacionColumn = anuenciaObservacionRepository.obtenerAnuenciaObservacionColumn(
					tablaColumna.get().getId(), null, null, idEntidadGenerica, null, null);

			anuenciaDoc = this.anuenciaDocumentoRepository.findById(idEntidadGenerica);

		} else if (codigoEntidad.equals(ENTIDAD_SUBCATEGORIA_DOCUMENTO)) {
			observacionColumn = anuenciaObservacionRepository.obtenerAnuenciaObservacionColumn(
					tablaColumna.get().getId(), null, null, null, idEntidadGenerica, null);
		}

		if (observacionColumn.isPresent()) {
			objObservacionDto.setAnuenciaObservacion(
					anuenciaObservacionMapperImpl.mapAnuenciaObservacion(observacionColumn.get()));
		}

		objObservacionDto.setTablaColumna(tablaColumnaMapperImpl.mapTablaColumna(tablaColumna.get()));

		if (anuenciaDoc != null) {
			objObservacionDto.getTablaColumna()
					.setDatoOpcional(anuenciaDoc.get().getDocumentoRequerido().getDocumento().getDescripcion());
		}

		return objObservacionDto;
	}

	/**
	 * @param listaObservacionDto,listade observaciones realizadas.
	 * @return listaObservacionDto,lista de observaciones guardas.
	 */
	@Override
	@Transactional
	public List<AnuenciaObservacionDto> actualizarObservacionesMasivo(List<AnuenciaObservacionDto> listaObservacionDto, String usuarioSesion, Long id_paquete,String estatusApruebaRechaza)
			throws Exception {
		try {
			List<AnuenciaObservacionDto> observacionReturnLista = new ArrayList<AnuenciaObservacionDto>();
			if (listaObservacionDto.isEmpty()) {
				throw new RuntimeException("No se encontraron observaciones que guardar.");
			}

			if(id_paquete == null) {
				throw new RuntimeException("No se recibio el parametro de id del paquete: " + id_paquete);
			}
			
			Optional<AnuenciaObservacionPaquete> paqueteValidacion = paqueteRepository.findById(id_paquete);
			
			
			listaObservacionDto.forEach(objObservacionDto -> {
				 try {
					 
					 if(objObservacionDto.getIdPaqueteObservacion() != paqueteValidacion.get().getId()) {
						 throw new RuntimeException("El id "+ id_paquete+ ": no pertenece al paquete: " + paqueteValidacion.get().getId()); 
					 }
					 
					 objObservacionDto.setCodigoEstatusObservacion(estatusApruebaRechaza);
					 objObservacionDto.setUsuarioApruebaRechaza(usuarioSesion);
					 objObservacionDto.setFechaApruebaRechaza(new Date());
					 
					 
					 observacionReturnLista.add(this.actualizarAnuenciaObservacion(objObservacionDto,objObservacionDto.getId()));
				} catch (Exception e) {
					e.printStackTrace();
				}
			});

			return observacionReturnLista;
		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());

			throw new RuntimeException(e.getMessage());
		}
	}

	/**
	 * Metodo para obtener las lista de columnas a observar.
	 * 
	 * @param codigoEntidad,codigode
	 *            la entidad para observar.
	 * @param folio_anuencia,folio
	 *            de la anuencia a observar.
	 * @return lista de TablaColumnaDto
	 */
	@Override
	public List<ObservacionDto> obtenerColumnasTablasObservar(String codigoEntidad, Long idEntidadBuscar,
			AnuenciaObservacionPaquete paquete) throws Exception {

		try {
			List<ObservacionDto> observacionList = new ArrayList<ObservacionDto>();

			List<TablaColumna> listaColumnObservacion = new ArrayList<TablaColumna>();

			if (StringUtils.isEmpty(codigoEntidad)) {
				throw new RuntimeException(
						"No se obtuvo el codigo de la entidad para obtener las columnas para observar.");
			}

			/**
			 * Proceso de busqueda de las columnas configuradas para observacion.
			 */
			Optional<Tabla> tablaEntidad = tablaRepository.findByCodigo(codigoEntidad);

			if (!tablaEntidad.isPresent()) {
				throw new RuntimeException("No se obtuvo el objeto Tabla con el codigo: " + codigoEntidad);
			}

			listaColumnObservacion = tablaColumnaRepository.findByTabla(tablaEntidad.get());

			/**
			 * Proceso de obtener observaciones segun las columnas definidas a observar por
			 * la entidad recibida como parametro.
			 */
			if (!CollectionUtils.isEmpty(listaColumnObservacion)) {
				listaColumnObservacion.forEach(column -> {
					/**
					 * Declaracion de variables locales del metodo
					 */
					Optional<AnuenciaObservacion> observacionColumn = null;
					ObservacionDto objObservacionDto = new ObservacionDto();

					/**
					 * Criteria que evalua en la base de datos si existe observacion para la columna
					 * en cuestion.
					 */

					observacionColumn = anuenciaObservacionRepository.obtenerAnuenciaObservacionColumn(column.getId(),
							idEntidadBuscar, null, null, null, paquete.getId());

					if (observacionColumn.isPresent()) {
						objObservacionDto.setAnuenciaObservacion(
								anuenciaObservacionMapperImpl.mapAnuenciaObservacion(observacionColumn.get()));

						/**
						 * Se agrega al dto de lista de observaciones su respectiva columna.
						 */

						objObservacionDto.setTablaColumna(tablaColumnaMapperImpl.mapTablaColumna(column));

						observacionList.add(objObservacionDto);
					}

				});

			} else {
				throw new RuntimeException("No se encontraron columnas para observar de la entidad : " + codigoEntidad);
			}

			return observacionList;
		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());

			throw new RuntimeException(e.getMessage());
		}
	}

	/**
	 * @param anuenciaObservacionDto
	 *            -objeto que se recibe para convertirlo a tipo AnuenciaObservacion.
	 * @return AnuenciaObservacion -Objeto a realizar la operacion de save o update
	 *         en BD.
	 */
	@Transactional
	private AnuenciaObservacion convertEntityObservacion(AnuenciaObservacionDto anuenciaObservacionDto,
			AnuenciaObservacionPaquete paquete) {

		/**
		 * Declaracion de variables locales propias del metodo para el guardado o
		 * actualizacion de una anuencia Observacion.
		 */

		Optional<AnuenciaLote> anuenciaLote = null;
		Optional<AnuenciaDocumento> anuenciaDocumento = null;
		Optional<SubCategoriaDocumento> subCatDocumewento = null;
		Optional<TipoObservacion> tipoObservacion = null;
		Optional<EstatusObservacion> estatusObservacion = null;
		User usuarioRegistro = null;
		User usuarioDatoFinal = null;
		User usuarioApruebaRechaza = null;

		/**
		 * Control de validaciones para el alta de una observacion
		 */
		if (anuenciaObservacionDto == null) {
			throw new RuntimeException("No se encontro el objeto observacion");
		}
		
		if (anuenciaObservacionDto.getUsuarioRegistro() == null) {
			throw new RuntimeException("No se encontro el parametro usuario");
		}

		if (anuenciaObservacionDto.getModulo().equals(ENTIDAD_ANUENCIA)) {

			if (anuenciaObservacionDto.getIdAnuencia() == null)
				throw new RuntimeException("El id de la anuencia es requerido");

		} else if (anuenciaObservacionDto.getModulo().equals(ENTIDAD_ANUENCIA_LOTE)) {
			
			if (anuenciaObservacionDto.getIdAnuenciaLote() == null)
				throw new RuntimeException("El id de la anuencia lote es requerido");

		} else if (anuenciaObservacionDto.getModulo().equals(ANUENCIA_DOCUMENTO)) {
			
			if (anuenciaObservacionDto.getIdAnuenciaDocumento() == null)
				throw new RuntimeException("El id de la anuencia lote es requerido");

		} else if (anuenciaObservacionDto.getModulo().equals(ENTIDAD_SUBCATEGORIA_DOCUMENTO)) {
			if (anuenciaObservacionDto.getIdSubCatDocumento() == null)
				throw new RuntimeException("El id del SubCategoria Documento es requerido");
		}

		if (anuenciaObservacionDto.getIdTablaColumna() == null) {
			throw new RuntimeException("No se obtuvo el id Tabla Columna: ");
		}

		if (anuenciaObservacionDto.getUsuarioRegistro() != null) {
			usuarioRegistro = userRepository.findByUsuario(anuenciaObservacionDto.getUsuarioRegistro());

			if (usuarioRegistro == null) {
				throw new RuntimeException("No se obtuvo el objeto Usuario Registra: " + anuenciaObservacionDto.getUsuarioRegistro());
			}
		}

		if (anuenciaObservacionDto.getUsuarioDatoFinal() != null) {
			usuarioDatoFinal = userRepository.findByUsuario(anuenciaObservacionDto.getUsuarioDatoFinal());

			if (usuarioDatoFinal == null) {
				throw new RuntimeException("No se obtuvo el objeto Usuario Capturista del Dato final: " + anuenciaObservacionDto.getUsuarioDatoFinal());
			}
		}

		Optional<TablaColumna> tablaColumna = tablaColumnaRepository
				.findById(anuenciaObservacionDto.getIdTablaColumna());

		if (!tablaColumna.isPresent()) {
			throw new RuntimeException("No se obtuvo el objeto Tabla Columna con el id: " + anuenciaObservacionDto.getIdTablaColumna());
		}

		if (anuenciaObservacionDto.getModulo() == null) {
			throw new RuntimeException("El Modulo es requerido");
		}

		if (anuenciaObservacionDto.getIdAnuenciaLote() != null) {
			anuenciaLote = anuenciaLoteRepository.findById(anuenciaObservacionDto.getIdAnuenciaLote());

			if (!anuenciaLote.isPresent()) {
				throw new RuntimeException("No se obtuvo el objeto Anuencia Lote con el id: " + anuenciaObservacionDto.getIdAnuenciaLote());
			}
		}

		if (anuenciaObservacionDto.getIdAnuenciaDocumento() != null) {
			anuenciaDocumento = anuenciaDocumentoRepository.findById(anuenciaObservacionDto.getIdAnuenciaDocumento());

			if (!anuenciaDocumento.isPresent()) {
				throw new RuntimeException("No se obtuvo el objeto Anuencia Documento con el id: " + anuenciaObservacionDto.getIdAnuenciaDocumento());
			}
		}

		if (anuenciaObservacionDto.getIdSubCatDocumento() != null) {
			subCatDocumewento = categoriaDocumentoRepository.findById(anuenciaObservacionDto.getIdSubCatDocumento());

			if (!subCatDocumewento.isPresent()) {
				throw new RuntimeException("No se obtuvo el objeto Sub Categoria de Documento con el id: " + anuenciaObservacionDto.getIdSubCatDocumento());
			}
		}

		if (anuenciaObservacionDto.getTipoObservacion() != null) {
			tipoObservacion = this.tipoObservacionRepository.findByCodigo(anuenciaObservacionDto.getTipoObservacion().getCodigo());
		}

		if(anuenciaObservacionDto.getCodigoEstatusObservacion() != null) {
			estatusObservacion = estatusObservacionRepository.findByCodigo(anuenciaObservacionDto.getCodigoEstatusObservacion() );

			if (!estatusObservacion.isPresent()) {
				throw new RuntimeException("No se obtuvo el estatus con codigo: " + anuenciaObservacionDto.getCodigoEstatusObservacion() );
			}
			
		}
	
		if(anuenciaObservacionDto.getUsuarioApruebaRechaza() != null) {
			usuarioApruebaRechaza = userRepository.findByUsuario(anuenciaObservacionDto.getUsuarioApruebaRechaza());
			
			if (usuarioApruebaRechaza == null) {
				throw new RuntimeException("No se obtuvo el Usuario " + anuenciaObservacionDto.getUsuarioDatoFinal()+ "que aprueba o rechaza la observacion");
			}
		}
		
		AnuenciaObservacion anuenciaObservacionSave = anuenciaObservacionMapperImpl.populateAnuenciaObservacion(
				anuenciaObservacionDto, tablaColumna.get(),
				paquete.getAnuencia() != null ? paquete.getAnuencia() : null,
				anuenciaLote != null ? anuenciaLote.get() : null,
				anuenciaDocumento != null ? anuenciaDocumento.get() : null, paquete, usuarioRegistro, usuarioDatoFinal,
				subCatDocumewento != null ? subCatDocumewento.get() : null,
				tipoObservacion != null ? tipoObservacion.get() : null,
				estatusObservacion != null ? estatusObservacion.get() : null,
				usuarioApruebaRechaza != null ? usuarioApruebaRechaza : null);

		return anuenciaObservacionSave;
	}

	@Transactional
	private AnuenciaObservacionPaquete convertEntityPaqueteObservacion(AnuenciaObservacionPaqueteDto paqueteDto) {
		Optional<Anuencia> anuencia = null;
		Optional<EstatusObservacion> estatusObservacion = null;
		User usuarioRegistra = null;
		User usuarioSolventa = null;
		User usuarioEnvia = null;
		User usuarioAprueba = null;

		if (paqueteDto == null) {
			throw new RuntimeException("No se obtuvo el objeto Paquete");
		}

		if (paqueteDto.getIdAnuencia() != null) {
			anuencia = anuenciaRepository.findById(paqueteDto.getIdAnuencia());

			if (!anuencia.isPresent()) {
				throw new RuntimeException("No se obtuvo el objeto Anuencia con el id: " + paqueteDto.getIdAnuencia());
			}
		} else {
			throw new RuntimeException("No se obtuvo el id de anuencia");
		}

		estatusObservacion = estatusObservacionRepository.findByCodigo(paqueteDto.getEstatusPaquete());

		if (!estatusObservacion.isPresent()) {
			throw new RuntimeException("No se obtuvo el estatus con codigo: " + paqueteDto.getEstatusPaquete());
		}

		if (paqueteDto.getUsuarioRegistro() != null) {
			usuarioRegistra = userRepository.findByUsuario(paqueteDto.getUsuarioRegistro());

			if (usuarioRegistra == null) {
				throw new RuntimeException(
						"No se obtuvo el objeto Usuario Registra: " + paqueteDto.getUsuarioRegistro());
			}
		}

		/**
		 * Cuando el usuario solventa la observacion.
		 */
		if (paqueteDto.getUsuarioSolventa() != null) {
			usuarioSolventa = userRepository.findByUsuario(paqueteDto.getUsuarioSolventa());

			if (usuarioSolventa == null) {
				throw new RuntimeException(
						"No se obtuvo el objeto Usuario Solventa: " + paqueteDto.getUsuarioSolventa());
			}
		}

		/**
		 * Cuando el usuario envia la observacion.
		 */
		if (paqueteDto.getUsuarioEnvio() != null) {
			usuarioEnvia = userRepository.findByUsuario(paqueteDto.getUsuarioEnvio());

			if (usuarioEnvia == null) {
				throw new RuntimeException("No se obtuvo el objeto Usuario Envia: " + paqueteDto.getUsuarioEnvio());
			}
		}

		/**
		 * Cuando el usuario aprueba la observacion.
		 */
		if (paqueteDto.getUsuarioAprueba() != null) {
			usuarioAprueba = userRepository.findByUsuario(paqueteDto.getUsuarioAprueba());

			if (usuarioAprueba == null) {
				throw new RuntimeException("No se obtuvo el objeto Usuario Aprueba: " + paqueteDto.getUsuarioAprueba());
			}
		}

		return anuenciaObservacionMapperImpl.populateAnuenciaObservacionPaquete(paqueteDto, anuencia.get(),
				usuarioRegistra, usuarioEnvia, usuarioSolventa, usuarioAprueba, estatusObservacion.get());
	}

	@SuppressWarnings("null")
	@Transactional
	public AnuenciaObservacionPaquete validaExistenciaPaquete(Long idAnuencia) throws Exception {
		AnuenciaObservacionPaquete objPaquete = null;

		Optional<Anuencia> consultaAnuencia = anuenciaRepository.findById(idAnuencia);
		List<AnuenciaObservacionPaquete> listaPaquete = paqueteRepository.findByAnuencia(consultaAnuencia.get());

		if (!CollectionUtils.isEmpty(listaPaquete)) {

			for (AnuenciaObservacionPaquete paquete : listaPaquete) {

				if (paquete.getEstatusObservacion().getCodigo().equals(REGISTRADA)
						|| (paquete.getEstatusObservacion().getCodigo().equals(ENVIADA))) {
					objPaquete = paquete;
				}
			}
		}

		return objPaquete;
	}

	@Override
	@Transactional
	public AnuenciaObservacionPaqueteDto actualizarPaqueteObservacion(AnuenciaObservacionPaqueteDto paqueteDto,
			long idPaquete, String usuario) throws Exception {
		try {			
			Optional<EstatusAnuencia> estutusAnuencia = null;
			AnuenciaObservacionPaqueteDto observacionPaqueteProcedoDto = new AnuenciaObservacionPaqueteDto();
			/**
			 * Consulta por id de la anuencia observacion para corroborar si encuentra en BD
			 * el registro a actualizar.
			 */
			Optional<AnuenciaObservacionPaquete> consultaPaquete = paqueteRepository.findById(idPaquete);

			if (!consultaPaquete.isPresent()) {
				throw new RuntimeException(
						"No se obtuvo la anuencia Observacion Paquete con el el id: " + paqueteDto.getId());
			}

			// SE ACTUALIZA EL PAQUETE.
			AnuenciaObservacionPaquete paqueteResponse = paqueteRepository
					.save(this.convertEntityPaqueteObservacion(paqueteDto));

			observacionPaqueteProcedoDto = anuenciaObservacionMapperImpl.mapAnuenciaObservacionPaquete(paqueteResponse);

			if (paqueteDto.getEstatusPaquete().equals(REVISADA) || paqueteDto.getEstatusPaquete().equals(ENVIADA)
					|| paqueteDto.getEstatusPaquete().equals(SOLVENTADA)) {
				Optional<Anuencia> anuenciaUpdateEstatus = anuenciaRepository.findById(paqueteDto.getIdAnuencia());
				
				if (!anuenciaUpdateEstatus.isPresent()) {
					throw new RuntimeException("No se obtuvo la anuencia con id: " + paqueteDto.getIdAnuencia());
				}

				if (paqueteDto.getEstatusPaquete().equals(REVISADA)) {

					if (paqueteDto.getCompuerta() == null)
						throw new RuntimeException("No se obtuvo la compuerta");

					ProcesoDto procesoDto = this.procesoService.realizarActividad(paqueteDto.getCompuerta(), usuario);
					observacionPaqueteProcedoDto.setProceso(procesoDto);
				} else if (paqueteDto.getEstatusPaquete().equals(ENVIADA)) {					
					estutusAnuencia = anuenciaEstatusRepository.findByCodigo(CON_OBSERVACIONES);
					
					if (!estutusAnuencia.isPresent()) {
						throw new RuntimeException("No se obtuvo el estatus de la anuencia");
					}

					if (paqueteDto.getCompuerta() == null)
						throw new RuntimeException("No se obtuvo la compuerta");

					if (paqueteDto.getCodigoEvento() == null)
						throw new RuntimeException("No se obtuvo el codigo del evento");

					if (usuario == null)
						throw new RuntimeException("No se obtuvo el usuario");

					// VALIDA LA COMPUERTA PARA GENERAR EL FLUJO DE LAS OBSERVACIONES Y PARTIR DE
					// ELLO LLEVAR SU SEGUIMIENTO.					
					ProcesoDto procesoDto = this.procesoService.validarCompuertaBasadaEvento(paqueteDto.getCompuerta(),
							paqueteDto.getCodigoEvento(), usuario);					
					observacionPaqueteProcedoDto.setProceso(procesoDto);
					
					// SE ACTUALIZA LA ANUENCIA CON OBSERVACIONES.
					anuenciaUpdateEstatus.get().setEstatusAnuencia(estutusAnuencia.get());

					if (anuenciaUpdateEstatus.get().getNumeroEnviosRevision() != null) {
						Long numeroEnvio = new Long(anuenciaUpdateEstatus.get().getNumeroEnviosRevision());

						numeroEnvio = numeroEnvio + 1;
						anuenciaUpdateEstatus.get().setNumeroEnviosRevision(Long.toString(numeroEnvio));

					} else {
						anuenciaUpdateEstatus.get().setNumeroEnviosRevision("1");
					}

					anuenciaUpdateEstatus.get().setEstatusAnuencia(estutusAnuencia.get());
					this.anuenciaRepository.save(anuenciaUpdateEstatus.get());

				} else if (paqueteDto.getEstatusPaquete().equals(SOLVENTADA)) {
					estutusAnuencia = anuenciaEstatusRepository.findByCodigo(OBSERVACION_SOLVENTADA);

					if (!estutusAnuencia.isPresent()) {
						throw new RuntimeException("No se obtuvo el estatus de la anuencia");
					}

					if (paqueteDto.getCompuerta() == null)
						throw new RuntimeException("No se obtuvo la compuerta");

					if (usuario == null)
						throw new RuntimeException("No se obtuvo el usuario");

					ProcesoDto procesoDto = this.procesoService.realizarActividad(paqueteDto.getCompuerta(), usuario);
					observacionPaqueteProcedoDto.setProceso(procesoDto);

					// SE ACTUALIZA LA ANUENCIA A OBSERVACIONES SOLVENTADAS.
					anuenciaUpdateEstatus.get().setEstatusAnuencia(estutusAnuencia.get());
					this.anuenciaRepository.save(anuenciaUpdateEstatus.get());
				}
			}

			return observacionPaqueteProcedoDto;

		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());
			System.out.println("---------------------------------------------------------------------------------------");
			System.out.println("Error: " + e.getMessage());
			System.out.println("---------------------------------------------------------------------------------------");
			throw new RuntimeException(e.getMessage());
		}
	}

	@Override
	public List<PaqueteModuloObservacionDto> getPaqueteObservacionDetalle(long idAnuencia) {
		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(idAnuencia);

		List<PaqueteModuloObservacionDto> listaPaquetesDto = new ArrayList<PaqueteModuloObservacionDto>();

		List<AnuenciaObservacionPaquete> listaPaquetePorAnuencia = paqueteRepository
				.findByAnuencia(anuenciaConsulta.get());

		listaPaquetePorAnuencia.forEach(paquete -> {

			PaqueteModuloObservacionDto paqueteDto = new PaqueteModuloObservacionDto();

			List<ObservacionDto> listaAnuencia = new ArrayList<ObservacionDto>();
			List<ObservacionDto> listaLote = new ArrayList<ObservacionDto>();
			List<ObservacionDto> listaAnuenciaDocumento = new ArrayList<ObservacionDto>();
			List<ObservacionDto> listaSubCatDocumento = new ArrayList<ObservacionDto>();

			AnuenciaObservacionPaqueteDto paqueteObserDto = anuenciaObservacionMapperImpl
					.mapAnuenciaObservacionPaquete(paquete);
			paqueteDto.setPaquete(paqueteObserDto);

			paquete.getObservaciones().forEach(observacion -> {
				ObservacionDto observacionDto = new ObservacionDto();
				observacionDto.setObservacionPaquete(paqueteObserDto);

				observacionDto
						.setAnuenciaObservacion(anuenciaObservacionMapperImpl.mapAnuenciaObservacion(observacion));

				observacionDto.setTablaColumna(tablaColumnaMapperImpl.mapTablaColumna(observacion.getTablaColumna()));

				if (observacion.getTablaColumna().getTabla().getCodigo().equals(ENTIDAD_ANUENCIA)) {
					listaAnuencia.add(observacionDto);
				}

				else if (observacion.getTablaColumna().getTabla().getCodigo().equals(ENTIDAD_ANUENCIA_LOTE)) {
					listaLote.add(observacionDto);
				}

				else if (observacion.getTablaColumna().getTabla().getCodigo().equals(ANUENCIA_DOCUMENTO)) {
					listaAnuenciaDocumento.add(observacionDto);
				}

				else if (observacion.getTablaColumna().getTabla().getCodigo().equals(ENTIDAD_SUBCATEGORIA_DOCUMENTO)) {
					listaSubCatDocumento.add(observacionDto);
				}
			});

			paqueteDto.setListaAnuencia(listaAnuencia);
			paqueteDto.setListaLote(listaLote);
			paqueteDto.setListaAnuenciaDocumento(listaAnuenciaDocumento);
			paqueteDto.setListaSubCatDocumento(listaSubCatDocumento);

			listaPaquetesDto.add(paqueteDto);
		});

		return listaPaquetesDto;
	}

	/**
	 * Obtiene todas las observaciones asociadas a una anuencia y perteneciente aun
	 * paquete que esta en estatus ENVIADA.Y poderlas solventar.
	 */
	@Override
	public List<AnuenciaObservacionDto> getObservacionesGenerales(long id_anuencia) {
		List<AnuenciaObservacionDto> observacionesDto = new ArrayList<AnuenciaObservacionDto>();

		Optional<EstatusObservacion> estadoObservacion = null;
		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(id_anuencia);

	
		if (anuenciaConsulta.isPresent()) {
			
			if(anuenciaConsulta.get().getEstatusAnuencia().getCodigo().equals(EstatusAnuencia.EN_VALIDACION) || 
					anuenciaConsulta.get().getEstatusAnuencia().getCodigo().equals(EstatusAnuencia.OBSERVACION_SOLVENTADA)) {
				estadoObservacion =  estatusObservacionRepository.findByCodigo(REGISTRADA);
			}else {
				estadoObservacion =  estatusObservacionRepository.findByCodigo(ENVIADA);
			}
			Optional<AnuenciaObservacionPaquete> paquete = paqueteRepository
					.findByAnuenciaAndEstatusObservacion(anuenciaConsulta.get(), estadoObservacion.get());

			if (paquete.isPresent()) {
				paquete.get().getObservaciones().forEach(data -> {
					observacionesDto.add(this.anuenciaObservacionMapperImpl.mapAnuenciaObservacion(data));
				});
			}
		}

		return observacionesDto;
	}

	@Override
	@Transactional
	public AnuenciaObservacionSolventaDto updateAnuenciaSolventa(AnuenciaObservacionSolventaDto solventa,
			String usuarioSesion) throws Exception {
		try {

			AnuenciaObservacionSolventaDto response = new AnuenciaObservacionSolventaDto();
			Optional<Anuencia> anuenciaGet = anuenciaRepository.findById(solventa.getAnuencia().getId());

			if (solventa.getObservacion().getId() != null) {
				solventa.getObservacion().setFechaDatoFinal(new Date());
				solventa.getObservacion().setCodigoEstatusObservacion(EstatusObservacion.SOLVENTADA);
				
				AnuenciaObservacionDto observacion = this.actualizarAnuenciaObservacion(solventa.getObservacion(),
						solventa.getObservacion().getId());
				response.setObservacion(observacion);

				AnuenciaDto anuencia = this.anuenciaServiceImpl.actualizarAnuencia(solventa.getAnuencia().getId(),
						solventa.getAnuencia());
				response.setAnuencia(anuencia);

				logger.info("Captura Dato final {} de la observacion por el usuario{}:", observacion.getDatoFinal(),
						usuarioSesion);
			} else {
				TipoObservacionDto tipoDto = new TipoObservacionDto();
				tipoDto.setCodigo(TIPO_MODIFICO_DATO);
				
				ObservacionDto observacionDto = this.getColumnObservar(ENTIDAD_ANUENCIA,
						solventa.getObservacion().getNombreColumna(), solventa.getAnuencia().getId());
				AnuenciaObservacionPaqueteDto paquete = new AnuenciaObservacionPaqueteDto();
				paquete.setIdAnuencia(solventa.getAnuencia().getId());
				paquete.setEstatusPaquete(ENVIADA);

				observacionDto.setAnuenciaObservacion(solventa.getObservacion());
				observacionDto.getAnuenciaObservacion().setDatoFinal(solventa.getObservacion().getDatoFinal());
				observacionDto.getAnuenciaObservacion().setObservacion("Modificado por el usuario.");
				observacionDto.getAnuenciaObservacion().setFechaDatoFinal(new Date());
				observacionDto.getAnuenciaObservacion().setUsuarioDatoFinal(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setUsuarioRegistro(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setIdAnuencia(solventa.getAnuencia().getId());
				observacionDto.setObservacionPaquete(paquete);
				observacionDto.getAnuenciaObservacion().setIdTablaColumna(observacionDto.getTablaColumna().getId());
				observacionDto.getAnuenciaObservacion().setTipoObservacion(tipoDto);
				observacionDto.getAnuenciaObservacion().setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);

				// CONSULTA DE CONFIGURACION DE LA COLUMNA.

				Method getAnuencia = Anuencia.class.getMethod(observacionDto.getTablaColumna().getMetodoPrincipal());

				Object datoGenericoInicial = (Object) getAnuencia.invoke(anuenciaGet.get());

				if (observacionDto.getTablaColumna().getMetodoAdicional() != null) {
					Method getValue = Class
							.forName(AnuenciaHome.packageModel + observacionDto.getTablaColumna().getClazz())
							.getMethod(observacionDto.getTablaColumna().getMetodoAdicional());

					Object datoFinal = (Object) getValue.invoke(datoGenericoInicial);
					observacionDto.getAnuenciaObservacion().setDatoInicial(datoFinal.toString());
				} else {
					observacionDto.getAnuenciaObservacion().setDatoInicial(datoGenericoInicial.toString());
				}

				if (!observacionDto.getAnuenciaObservacion().getDatoInicial()
						.equals(observacionDto.getAnuenciaObservacion().getDatoFinal())) {
					AnuenciaObservacionDto observacion = this.guardarAnuenciaObservacion(observacionDto);
					response.setObservacion(observacion);

					AnuenciaDto anuencia = this.anuenciaServiceImpl.actualizarAnuencia(solventa.getAnuencia().getId(),
							solventa.getAnuencia());
					response.setAnuencia(anuencia);
				}

			}

			return response;
		} catch (Exception e) {
			logger.error("Error: ", e.getMessage());
			throw new RuntimeException(e.getMessage());
		}
	}

	@Override
	@Transactional
	public AnuenciaLoteSolventaObservacionDto updateAnuenciaLoteSolventa(AnuenciaLoteSolventaObservacionDto solventa,
			String usuarioSesion) throws Exception {

		try {
			AnuenciaLoteSolventaObservacionDto response = new AnuenciaLoteSolventaObservacionDto();

			if (solventa.getObservacion().getId() != null) {				

				solventa.getObservacion().setFechaDatoFinal(new Date());
				solventa.getObservacion().setCodigoEstatusObservacion(EstatusObservacion.SOLVENTADA);
				
				AnuenciaObservacionDto observacion = this.actualizarAnuenciaObservacion(solventa.getObservacion(),
						solventa.getObservacion().getId());

				response.setObservacion(observacion);

				AnuenciaLoteDto lote = this.loteServiceImpl.actualizar(solventa.getLote().getId(), solventa.getLote());
				response.setLote(lote);

				logger.info("Captura Dato final {} de la observacion {}:", observacion.getDatoFinal(),
						observacion.getId());
			} else {				
				Optional<AnuenciaLote> anuenciaLoteGet = anuenciaLoteRepository.findById(solventa.getLote().getId());
				
				ObservacionDto observacionDto = this.getColumnObservar(ENTIDAD_ANUENCIA_LOTE,
						solventa.getObservacion().getNombreColumna(), solventa.getLote().getId());				
				TipoObservacionDto tipoDto = new TipoObservacionDto();
				tipoDto.setCodigo(TIPO_MODIFICO_DATO);
				
				AnuenciaObservacionPaqueteDto paquete = new AnuenciaObservacionPaqueteDto();
				paquete.setIdAnuencia(solventa.getObservacion().getIdAnuencia());
				paquete.setEstatusPaquete(ENVIADA);				
				observacionDto.setAnuenciaObservacion(solventa.getObservacion());
				observacionDto.getAnuenciaObservacion().setDatoFinal(solventa.getObservacion().getDatoFinal());
				observacionDto.getAnuenciaObservacion().setObservacion("Modificado por el usuario.");
				observacionDto.getAnuenciaObservacion().setFechaDatoFinal(new Date());
				observacionDto.getAnuenciaObservacion().setUsuarioDatoFinal(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setUsuarioRegistro(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setIdAnuenciaLote(solventa.getLote().getId());
				observacionDto.getAnuenciaObservacion().setIdAnuencia(solventa.getObservacion().getIdAnuencia());
				observacionDto.setObservacionPaquete(paquete);
				observacionDto.getAnuenciaObservacion().setIdTablaColumna(observacionDto.getTablaColumna().getId());
				observacionDto.getAnuenciaObservacion().setTipoObservacion(tipoDto);
				observacionDto.getAnuenciaObservacion().setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);
								
				Method getValueField = AnuenciaLote.class
						.getMethod(observacionDto.getTablaColumna().getMetodoPrincipal());				
				Object datoGenericoInicial = (Object) getValueField.invoke(anuenciaLoteGet.get());				
				if (observacionDto.getTablaColumna().getMetodoAdicional() != null) {					
					Method getValue = Class
							.forName(AnuenciaHome.packageModel + observacionDto.getTablaColumna().getClazz())
							.getMethod(observacionDto.getTablaColumna().getMetodoAdicional());					
					if (datoGenericoInicial != null) {
						Object datoFinal = (Object) getValue.invoke(datoGenericoInicial);
						observacionDto.getAnuenciaObservacion().setDatoInicial(datoFinal.toString());
					}
					else{
					     //Object datoFinal = (Object)
						observacionDto.getAnuenciaObservacion().setDatoInicial("");						
					}
				} else {
					observacionDto.getAnuenciaObservacion().setDatoInicial(datoGenericoInicial.toString());					
				}				
				if (!observacionDto.getAnuenciaObservacion().getDatoInicial()
						.equals(observacionDto.getAnuenciaObservacion().getDatoFinal())) {
					AnuenciaObservacionDto observacion = this.guardarAnuenciaObservacion(observacionDto);
					response.setObservacion(observacion);

					AnuenciaLoteDto lote = this.loteServiceImpl.actualizar(solventa.getLote().getId(),
							solventa.getLote());
					response.setLote(lote);
				}

			}

			return response;

		} catch (Exception e) {			
			logger.error("Error: ", e.getMessage());
			throw new RuntimeException(e.getMessage());
		}
	}

	@Override
	@Transactional
	public AnuenciaDocSolventaObserDto updateAnuenciaDocumentoSolventa(AnuenciaObservacionDto solventa,
			AnuenciaDocumento anuenciaDocumento, String Evento, String usuarioSesion, Long id_observacion,
			String columna) throws Exception {

		AnuenciaDocSolventaObserDto response = new AnuenciaDocSolventaObserDto();

		if (Evento.equals(EVENTO_ELIMINAR)) {

			List<AnuenciaObservacion> listaObservacionPorDoc = this.anuenciaObservacionRepository
					.findByAnuenciaDocumento(anuenciaDocumento);

			User usuario = this.userRepository.findByUsuario(usuarioSesion);

			if (usuario == null) {
				throw new RuntimeException("No se encontrol el usuario " + usuarioSesion);
			}

			if (!CollectionUtils.isEmpty(listaObservacionPorDoc)) {

				listaObservacionPorDoc.forEach(obs -> {
					obs.setDatoFinal("El Archivo " + anuenciaDocumento.getNombreDocumento() + "  ha sido borrado");
					obs.setUsuarioDatoFinal(usuario);
					this.anuenciaObservacionRepository.save(obs);
				});

				anuenciaDocumento.setBorrado(Boolean.TRUE);
				anuenciaDocumentoRepository.save(anuenciaDocumento);
			} else {

				AnuenciaObservacionDto anuenciaObservacionDto = new AnuenciaObservacionDto();

				ObservacionDto observacionDto = this.getColumnObservar(ANUENCIA_DOCUMENTO, columna,
						anuenciaDocumento.getId());

				AnuenciaObservacionPaqueteDto paquete = new AnuenciaObservacionPaqueteDto();
				paquete.setIdAnuencia(anuenciaDocumento.getAnuencia().getId());
				paquete.setEstatusPaquete(ENVIADA);

				TipoObservacionDto tipoDto = new TipoObservacionDto();
				tipoDto.setCodigo(TIPO_ELIMINO_DOCUMENTO);
				
				observacionDto.setAnuenciaObservacion(anuenciaObservacionDto);

				observacionDto.getAnuenciaObservacion()
						.setDatoFinal("El Archivo " + anuenciaDocumento.getNombreDocumento() + "  ha sido eliminado");
				observacionDto.getAnuenciaObservacion().setDatoInicial(anuenciaDocumento.getNombreDocumento());
				observacionDto.getAnuenciaObservacion().setObservacion("Modificado por el usuario.");
				observacionDto.getAnuenciaObservacion().setFechaDatoFinal(new Date());
				observacionDto.getAnuenciaObservacion().setUsuarioDatoFinal(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setUsuarioRegistro(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setIdAnuenciaDocumento(anuenciaDocumento.getId());
				observacionDto.getAnuenciaObservacion().setIdAnuencia(anuenciaDocumento.getAnuencia().getId());
				observacionDto.setObservacionPaquete(paquete);
				observacionDto.getAnuenciaObservacion().setModulo(ANUENCIA_DOCUMENTO);
				observacionDto.getAnuenciaObservacion().setIdTablaColumna(observacionDto.getTablaColumna().getId());
				observacionDto.getAnuenciaObservacion().setTipoObservacion(tipoDto);
				observacionDto.getAnuenciaObservacion().setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);

				AnuenciaObservacionDto observacion = this.guardarAnuenciaObservacion(observacionDto);

				anuenciaDocumento.setBorrado(Boolean.TRUE);
				anuenciaDocumentoRepository.save(anuenciaDocumento);

				response.setObservacion(observacion);
			}
		} else if (Evento.equals(EVENTO_NUEVO) || Evento.equals(EVENTO_ACTUALIZAR)) {
			Object datoGenericoInicial = null;
			
			ObservacionDto observacionDto = this.getColumnObservar(ANUENCIA_DOCUMENTO, solventa.getNombreColumna(),
					anuenciaDocumento.getId());

			TipoObservacionDto tipoDto = new TipoObservacionDto();
			
			AnuenciaObservacionPaqueteDto paquete = new AnuenciaObservacionPaqueteDto();
			paquete.setIdAnuencia(anuenciaDocumento.getAnuencia().getId());
			paquete.setEstatusPaquete(ENVIADA);

			observacionDto.setAnuenciaObservacion(solventa);
			observacionDto.getAnuenciaObservacion().setDatoFinal(solventa.getDatoFinal());
			observacionDto.getAnuenciaObservacion().setFechaDatoFinal(new Date());
			observacionDto.getAnuenciaObservacion().setUsuarioDatoFinal(usuarioSesion);
			observacionDto.getAnuenciaObservacion().setUsuarioRegistro(usuarioSesion);
			observacionDto.getAnuenciaObservacion().setIdAnuenciaDocumento(anuenciaDocumento.getId());
			observacionDto.getAnuenciaObservacion().setIdAnuencia(anuenciaDocumento.getAnuencia().getId());
			observacionDto.setObservacionPaquete(paquete);
			observacionDto.getAnuenciaObservacion().setModulo(ANUENCIA_DOCUMENTO);
			observacionDto.getAnuenciaObservacion().setIdTablaColumna(observacionDto.getTablaColumna().getId());
			observacionDto.getAnuenciaObservacion().setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);
			
			if (Evento.equals(EVENTO_NUEVO)) {
				tipoDto.setCodigo(TIPO_AGREGO_DOCUMENTO);
				
				observacionDto.getAnuenciaObservacion()
						.setObservacion("El archivo " + anuenciaDocumento.getNombreDocumento() + " ha sido agregado.");
			} else {
				tipoDto.setCodigo(solventa.getPivoteTipoObservacion());
				
				observacionDto.getAnuenciaObservacion().setObservacion(
						"El archivo " + anuenciaDocumento.getNombreDocumento() + " ha sido modificado.");
			}

		
			
			Method getValueField = AnuenciaDocumento.class
					.getMethod(observacionDto.getTablaColumna().getMetodoPrincipal());

			if(Evento.equals(EVENTO_ACTUALIZAR)) {
				Optional<AnuenciaDocumento> anuDoc = this.anuenciaDocumentoRepository.findById(anuenciaDocumento.getId());
				
				datoGenericoInicial = (Object) getValueField.invoke(anuDoc.get());
				
			}else {
				datoGenericoInicial = (Object) getValueField.invoke(anuenciaDocumento);
			}
			
			
			if (observacionDto.getTablaColumna().getMetodoAdicional() != null) {
				Method getValue = Class.forName(AnuenciaHome.packageModel + observacionDto.getTablaColumna().getClazz())
						.getMethod(observacionDto.getTablaColumna().getMetodoAdicional());

				Object datoInicial = (Object) getValue.invoke(datoGenericoInicial);
				observacionDto.getAnuenciaObservacion().setDatoInicial(datoInicial.toString());
			} else {
				observacionDto.getAnuenciaObservacion().setDatoInicial(datoGenericoInicial.toString());
			}

			if ((!observacionDto.getAnuenciaObservacion().getDatoInicial()
					.equals(observacionDto.getAnuenciaObservacion().getDatoFinal())) 
					|| (observacionDto.getAnuenciaObservacion().getDatoInicial().equals(observacionDto.getAnuenciaObservacion().getDatoFinal())
							&& observacionDto.getTablaColumna().getColumna().equals("cve_anuencia_documento"))) {
				observacionDto.getAnuenciaObservacion().setTipoObservacion(tipoDto);
				AnuenciaObservacionDto observacion = this.guardarAnuenciaObservacion(observacionDto);
				response.setObservacion(observacion);
				response.setAplico(Boolean.TRUE);

			}else {
				response.setAplico(Boolean.FALSE);
			}	
		}

		return response;
	}

	@Override
	@Transactional
	public SubCatDocSolventaObservacionDto updateSubCategoriaDocumentoSolventa(AnuenciaObservacionDto solventa,
			SubCategoriaDocumento subCatDocumento, String Evento, String usuarioSesion, String tipoObservacion,
			String columna) throws Exception {

		SubCatDocSolventaObservacionDto response = new SubCatDocSolventaObservacionDto();

		if (Evento.equals(EVENTO_ELIMINAR)) {
			User usuario = this.userRepository.findByUsuario(usuarioSesion);

			if (usuario == null) {
				throw new RuntimeException("No se encontrol el usuario " + usuarioSesion);
			}

			List<AnuenciaObservacion> listaObservacionPorDoc = this.anuenciaObservacionRepository
					.findBySubCatDocumento(subCatDocumento);

			if (!CollectionUtils.isEmpty(listaObservacionPorDoc)) {

				listaObservacionPorDoc.forEach(obs -> {
					obs.setDatoFinal("El Archivo " + subCatDocumento.getNombre() + "  ha sido borrado");
					obs.setUsuarioDatoFinal(usuario);
					this.anuenciaObservacionRepository.save(obs);
				});

				subCatDocumento.setBorrado(Boolean.TRUE);
				categoriaDocumentoRepository.save(subCatDocumento);

			} else {
				AnuenciaObservacionDto anuenciaObservacionDto = new AnuenciaObservacionDto();

				ObservacionDto observacionDto = this.getColumnObservar(ENTIDAD_SUBCATEGORIA_DOCUMENTO, columna,
						subCatDocumento.getId());

				TipoObservacionDto tipoDto = new TipoObservacionDto();
				tipoDto.setCodigo(TIPO_ELIMINO_DOCUMENTO);
				
				AnuenciaObservacionPaqueteDto paquete = new AnuenciaObservacionPaqueteDto();
				paquete.setIdAnuencia(subCatDocumento.getAnuenciaLote().getAnuencia().getId());
				paquete.setEstatusPaquete(ENVIADA);

				observacionDto.setAnuenciaObservacion(anuenciaObservacionDto);

				observacionDto.getAnuenciaObservacion()
						.setDatoFinal("El Archivo " + subCatDocumento.getNombre() + "  ha sido eliminado");
				observacionDto.getAnuenciaObservacion().setDatoInicial(subCatDocumento.getNombre());
				observacionDto.getAnuenciaObservacion().setObservacion("Modificado por el usuario.");
				observacionDto.getAnuenciaObservacion().setFechaDatoFinal(new Date());
				observacionDto.getAnuenciaObservacion().setUsuarioDatoFinal(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setUsuarioRegistro(usuarioSesion);
				observacionDto.getAnuenciaObservacion().setIdSubCatDocumento(subCatDocumento.getId());
				observacionDto.getAnuenciaObservacion()
						.setIdAnuencia(subCatDocumento.getAnuenciaLote().getAnuencia().getId());
				observacionDto.setObservacionPaquete(paquete);
				observacionDto.getAnuenciaObservacion().setModulo(ENTIDAD_SUBCATEGORIA_DOCUMENTO);
				observacionDto.getAnuenciaObservacion().setIdTablaColumna(observacionDto.getTablaColumna().getId());
				observacionDto.getAnuenciaObservacion().setTipoObservacion(tipoDto);
				observacionDto.getAnuenciaObservacion().setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);

				AnuenciaObservacionDto observacion = this.guardarAnuenciaObservacion(observacionDto);

				subCatDocumento.setBorrado(Boolean.TRUE);
				categoriaDocumentoRepository.save(subCatDocumento);

				response.setObservacion(observacion);
			}
		} else if (Evento.equals(EVENTO_NUEVO) || Evento.equals(EVENTO_ACTUALIZAR)) {
			Object datoGenericoInicial = null;
			
			ObservacionDto observacionDto = this.getColumnObservar(ENTIDAD_SUBCATEGORIA_DOCUMENTO,
					solventa.getNombreColumna(), subCatDocumento.getId());

			TipoObservacionDto tipoDto = new TipoObservacionDto();
			
			
			AnuenciaObservacionPaqueteDto paquete = new AnuenciaObservacionPaqueteDto();
			paquete.setIdAnuencia(subCatDocumento.getAnuenciaLote().getAnuencia().getId());
			paquete.setEstatusPaquete(ENVIADA);

			observacionDto.setAnuenciaObservacion(solventa);
			observacionDto.getAnuenciaObservacion().setDatoFinal(solventa.getDatoFinal());
			observacionDto.getAnuenciaObservacion().setFechaDatoFinal(new Date());
			observacionDto.getAnuenciaObservacion().setUsuarioDatoFinal(usuarioSesion);
			observacionDto.getAnuenciaObservacion().setUsuarioRegistro(usuarioSesion);
			observacionDto.getAnuenciaObservacion().setIdSubCatDocumento(subCatDocumento.getId());
			observacionDto.getAnuenciaObservacion()
					.setIdAnuencia(subCatDocumento.getAnuenciaLote().getAnuencia().getId());
			observacionDto.setObservacionPaquete(paquete);
			observacionDto.getAnuenciaObservacion().setModulo(ENTIDAD_SUBCATEGORIA_DOCUMENTO);
			observacionDto.getAnuenciaObservacion().setIdTablaColumna(observacionDto.getTablaColumna().getId());
			observacionDto.getAnuenciaObservacion().setCodigoEstatusObservacion(EstatusObservacion.MODIFICADO);
			
			if (Evento.equals(EVENTO_NUEVO)) {
				
				tipoDto.setCodigo(TIPO_AGREGO_DOCUMENTO);
				
				observacionDto.getAnuenciaObservacion()
						.setObservacion("El archivo " + subCatDocumento.getNombre() + " ha sido agregado.");
			} else {
				
				tipoDto.setCodigo(solventa.getPivoteTipoObservacion());
				
				observacionDto.getAnuenciaObservacion()
						.setObservacion("El archivo " + subCatDocumento.getNombre() + " ha sido modificado.");
			}

			Method getValueField = SubCategoriaDocumento.class
					.getMethod(observacionDto.getTablaColumna().getMetodoPrincipal());
			
			if(Evento.equals(EVENTO_ACTUALIZAR)) {
				Optional<SubCategoriaDocumento> subCat = this.categoriaDocumentoRepository.findById(subCatDocumento.getId());
				
				datoGenericoInicial = (Object) getValueField.invoke(subCat.get());
				
			}else {
				datoGenericoInicial = (Object) getValueField.invoke(subCatDocumento);
			}
			
			if (observacionDto.getTablaColumna().getMetodoAdicional() != null) {
				Method getValue = Class.forName(AnuenciaHome.packageModel + observacionDto.getTablaColumna().getClazz())
						.getMethod(observacionDto.getTablaColumna().getMetodoAdicional());

				Object datoInicial = (Object) getValue.invoke(datoGenericoInicial);
				observacionDto.getAnuenciaObservacion().setDatoInicial(datoInicial.toString());
			} else {
				observacionDto.getAnuenciaObservacion().setDatoInicial(datoGenericoInicial.toString());
			}

			if (!observacionDto.getAnuenciaObservacion().getDatoInicial()
					.equals(observacionDto.getAnuenciaObservacion().getDatoFinal())) {
				observacionDto.getAnuenciaObservacion().setTipoObservacion(tipoDto);
				AnuenciaObservacionDto observacion = this.guardarAnuenciaObservacion(observacionDto);
				response.setObservacion(observacion);

			}	
		}

		return response;
	}
	
	public Map<String, Object> validaObservacionSinValidar(long id_anuencia) {
		Map<String, Object> mapCount = new HashMap<String, Object>();
		int contador = 0;
		int validadas = 0;
		mapCount.put("contador", 0);
		
		Optional<Anuencia> anuenciaConsulta = this.anuenciaRepository.findById(id_anuencia);
		
		List<AnuenciaObservacion> listaSinValidar = this.anuenciaObservacionRepository.observacionesSinValidar(anuenciaConsulta.get().getId());
		
		if (!CollectionUtils.isEmpty(listaSinValidar)) {
			
			for(AnuenciaObservacion obs: listaSinValidar) {
				
				if(obs.getEstatusObservacion().getCodigo().equals("OBSERVADO") 
						|| obs.getEstatusObservacion().getCodigo().equals("MODIFICADO") 
						|| obs.getEstatusObservacion().getCodigo().equals("SOLVENTADA")) {
					
					contador++;
				}else {
					validadas++;
				}
			}
			
			mapCount.put("contador", contador);
		}
		
		return mapCount;
	}
}
