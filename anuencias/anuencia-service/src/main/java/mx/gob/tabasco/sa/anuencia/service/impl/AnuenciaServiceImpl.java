package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.AUTORIZADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.CANCELADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.EN_CAPTURA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.EN_VALIDACION;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.FINALIZADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.FINALIZADA_RECHAZADA;
import static mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia.RECHAZADA;

import static mx.gob.tabasco.sa.anuencia.data.model.Anuencia.ENTIDAD_ANUENCIA;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.sql.Timestamp;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.crypto.Cipher;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.Tuple;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.bean.BandejaAnuencia;
import mx.gob.tabasco.sa.anuencia.data.bean.FirmaHash;
import mx.gob.tabasco.sa.anuencia.data.bean.Firmas;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDocumentorequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;
import mx.gob.tabasco.sa.anuencia.data.dto.EstatusAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.SubCategoriaDocumentoRequeridoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.TipoAnuenciaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Actividad;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacionPaquete;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoEntidades;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Flujo;
import mx.gob.tabasco.sa.anuencia.data.model.PeriodoAdministracion;
import mx.gob.tabasco.sa.anuencia.data.model.Proceso;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoNodo;
import mx.gob.tabasco.sa.anuencia.data.model.SubCategoriaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRequeridoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaLoteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionPaqueteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatAreaAdminRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoEntidadesRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EstatusAnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.FlujoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PeriodoAdministracionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProcesoNodoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.ProcesoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.SubCategoriaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.TipoAnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.AnuenciaMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.AnuenciaService;
import mx.gob.tabasco.sa.anuencia.utilerias.GeneradorHash;

/**
 *
 * @author Efrain gonzalez Ruiz
 *
 */

@Service("anuenciaServiceImpl")
@Transactional(readOnly = true)
public class AnuenciaServiceImpl implements AnuenciaService {
	
	public static final String SHA1 = "SHA-1";
	
	@Autowired
	ProcesoServiceImpl procesoService = new ProcesoServiceImpl();

	@Autowired
	private AnuenciaRepository anuenciaRepository;

	@Autowired
	private AnuenciaLoteRepository anuenciaLoteRepository;

	@Autowired
	private AnuenciaDocumentoRepository anuenciaDocumentoRepository;

	@Autowired
	private AnuenciaDocumentoRequeridoRepository anuenciaDocumentoRequeridoRepository;

	@Autowired
	private ProcesoRepository procesoRepository;

	@Autowired
	private EstatusAnuenciaRepository estatusAnuenciaRepository;

	@Autowired
	private TipoAnuenciaRepository tipoAnuenciaRepository;

	@Autowired
	private CatalogoEntidadesRepository catalogoEntidadesRepository;

	@Autowired
	private CatAreaAdminRepository catAreaAdminRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	AnuenciaConCopiaRepository anuenciaConCopiaRepository;
	
	@Autowired
	PeriodoAdministracionRepository periodoAdministracionRepository;

	@Autowired
	private ReporteComplementoServiceImpl reporteServiceImplement;

	@Autowired
	private FoliacionServiceImpl foliacionServiceImpl;

	@Autowired
	private AnuenciaDocumentoServiceImpl anuenciaDocumentoServiceImpl;

	private AnuenciaMapperImpl anuenciaMapperImpl = new AnuenciaMapperImpl();

	@Autowired
	private SubCategoriaServiceImpl subCategoriaServiceImpl;
	
	@Autowired
	ReporteServiceImpl reporteServiceImpl;

	@Autowired
	private EntityManager em;
	
	private GeneradorHash generaHash = new GeneradorHash();
	
	@Autowired
	private FlujoRepository flujoRepository;
	
	@Autowired
	private ProcesoNodoRepository procesoNodoRepository;
	
	@Autowired
	private AnuenciaObservacionPaqueteRepository paqueteRepository;
	
	@Autowired
	private AnuenciaObservacionRepository anuenciaObservacionRepository;
	
	@Autowired
	private SubCategoriaDocumentoRepository subCategoriaDocumentoRepository;
		
	@Autowired
	AnuenciaLoteServiceImpl anuenciaLoteServiceImpl;
	/*
	 * Método que guarda una anuencia.
	 */
	@Override
	@Transactional(readOnly = false)
	public AnuenciaDto guardarAnuencia(AnuenciaDto anuenciaDto) {
		EstatusAnuenciaDto estatusAnuenciaDto = new EstatusAnuenciaDto();

		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository.findByCodigo("REGISTROINTERNO");
		estatusAnuenciaDto.setId(estatus.get().getId());		
		anuenciaDto.setEstatusAnuenciaDto(estatusAnuenciaDto);
		anuenciaDto.setFechaSolicitud(new Date());
		anuenciaDto.setNumeroAnuencia(anuenciaRepository.getNumeroAnuencia());
		anuenciaDto.setActivo(true);

		Anuencia anuenciaSave = anuenciaRepository.save(this.convertEntity(anuenciaDto));

		// actualizacion de datos para reportes dictamen,oficio

		this.reporteServiceImplement.poblarDatosReportes(anuenciaSave.getId(),
				(anuenciaSave.getEstatusAnuencia().getCodigo()));

		return anuenciaMapperImpl.mapAnuencia(anuenciaSave);

	}

	/**
	 * Método que permite actualizar una anuencia.
	 * 
	 * @throws UnknownHostException
	 */
	@Override
	@Transactional
	public AnuenciaDto actualizarAnuencia(Long id_anuencia, AnuenciaDto anuenciaDto) throws UnknownHostException {

		Optional<Anuencia> anuencia = anuenciaRepository.findById(id_anuencia);

		if (!anuencia.isPresent()) {
			throw new RuntimeException("La Anuencia con id :" + " " + anuenciaDto.getId() + " " + "no existe");
		}
		System.out.println("getFechaOficioSolicitud:"+anuenciaDto.getFechaOficioSolicitud());
		System.out.println("getFechaSolicitud:"+anuenciaDto.getFechaSolicitud());

		Anuencia anuenciaupdate = anuenciaRepository.save(this.convertEntity(anuenciaDto));
		
		this.reporteServiceImplement.poblarDatosReportes(anuenciaupdate.getId(),
				(anuenciaupdate.getEstatusAnuencia().getCodigo()));

		return anuenciaMapperImpl.mapAnuencia(anuenciaupdate);
	}

	/**
	 * M�todo que devuleve la lista de todas las anuencias
	 */
	@Override
	public List<AnuenciaDto> listAnuencia() {
		List<Anuencia> listAnuencia = anuenciaRepository.findAll();

		// this.recalculoTotales(listAnuencia);

		return anuenciaMapperImpl.mapListAnuencia(listAnuencia);
	}
	
		
	@Override
	public List<BandejaAnuencia> listaAnuencia(){
		String sql=" SELECT a.cve_anuencia id, ta.codigo_tipo_anuencia codigoTipoAnuencia, ea.codigo_estatus_anuencia codigoEstatusAnuencia, " +
	            "	        ea.formatosalida_estatus_anuencia formatoSalidaEstatusAnuencia, a.fecha_solicitud_anuencia fechaSolicitud, a.cve_usuario_solicitante, " + 
				"			a.pre_validacion preValidacion, a.justificacion_anuencia justificacion, " +
				"			a.numero_lote_anuencia cantidadLotesAnuencia, a.monto_anuencia montoTotalAnuencia," +
				"           ta.formatosalida_tipo_anuencia formatoSalidaTipoAnuencia, " +
				"           ce.formatosalida_entidad formatoSalidaEntidad, " +
				"           ac.num_oficio_respuesta_anuencia numeroOficioRespuestaAnuencia, " +
				"			u.usuario usuarioSolicitante, a.fecha_ultimo_movimiento fechaMovimiento, coalesce(po.cuenta,0) cuentaObservacion " +
				"      FROM anuencias a " + 
				"     inner join tipo_anuencia ta on ta.cve_tipo_anuencia = a.cve_tipo_anuencia " + 
				"     inner join estatus_anuencia ea on ea.cve_estatus_anuencia = a.cve_estatus_anuencia " + 
				"     inner join cat_entidad ce on ce.cve_entidad = a.cve_entidad_solicitante " +
				"	  left join anuencia_complemento ac on ac.cve_anuencia = a.cve_anuencia " +		
				"     left join seguridad.usuario u on u.id = a.cve_usuario_solicitante " +
				"     left join (select count(0) cuenta, p3.idproceso from procesonodo p3, anuencias a3 where  p3.idnodo = 35 and  p3.idproceso = a3.id_proceso and  a3.cve_estatus_anuencia in (7,8) group by p3.idproceso) po on po.idproceso = a.id_proceso "
				;

		Query nativeQuery = em.createNativeQuery(sql, Tuple.class);
	
		List<Tuple> tuples = nativeQuery.getResultList();
		return tuples.stream()
            .map(t -> new BandejaAnuencia(t.get("id", Integer.class).longValue(), t.get("codigoTipoAnuencia", String.class), t.get("codigoEstatusAnuencia", String.class), 
            		t.get("numeroOficioRespuestaAnuencia", String.class),  t.get("fechaSolicitud", Date.class), t.get("formatoSalidaEntidad", String.class), t.get("formatoSalidaTipoAnuencia", String.class),
            		t.get("usuarioSolicitante", String.class), t.get("cantidadLotesAnuencia", Integer.class), t.get("montoTotalAnuencia", BigDecimal.class),            		
            		t.get("preValidacion", Short.class), t.get("justificacion", String.class), t.get("formatoSalidaEstatusAnuencia", String.class) ,t.get("fechaMovimiento", Date.class),
            		(BigInteger) t.get("cuentaObservacion") ))
            .collect(Collectors.toList());		 
}
	


	/*
	 * private void recalculoTotales(List<Anuencia> listAnuencia) { // TODO
	 * Auto-generated method stub listAnuencia.forEach(anuencia -> {
	 * this.recalculoTotal(anuencia); }); }
	 */

	/*
	 * private void recalculoTotal(Anuencia anuencia) { // TODO Auto-generated
	 * method stub anuencia.setCantidadLotes(0);
	 * anuencia.setTotalLotes(BigDecimal.ZERO);
	 * 
	 * anuencia.getLotes().forEach(lote -> { if (lote.getActivo().equals(true)) {
	 * anuencia.setCantidadLotes(anuencia.getCantidadLotes() + 1);
	 * anuencia.setTotalLotes(anuencia.getTotalLotes().add(lote.getMonto())); } });
	 * }
	 */

	/**
	 * M�todo que devuleve la lista de todas las entidades
	 */
	@Override
	@Transactional
	public List<CatalogoEntidadesDto> listEntidades() {
		CatalogoEntidades catalogoEntidades = new CatalogoEntidades();
		catalogoEntidades.setActivo(true);
		
		List<CatalogoEntidades> listEntidades = catalogoEntidadesRepository.findAll(Example.of(catalogoEntidades));

		return anuenciaMapperImpl.mapListEntidades(listEntidades);
	}

	/**
	 * Método que devuleve la lista de todas las areas administrativas
	 */
	@Override
	@Transactional
	public List<CatalogoAreaAdministrativaDto> listCatAreaAdmin() {
		CatalogoAreaAdministrativa catalogoAreaAdministrativa = new CatalogoAreaAdministrativa();
		catalogoAreaAdministrativa.setActivo(true);
		
		List<CatalogoAreaAdministrativa> listCatAreaAdmin = catAreaAdminRepository.findAll(Example.of(catalogoAreaAdministrativa));

		return anuenciaMapperImpl.mapListCatAreaAdmin(listCatAreaAdmin);
	}

	/**
	 * Método que devuleve la lista de todos los tipos de anuencia
	 */
	@Override
	@Transactional
	public List<TipoAnuenciaDto> listTipoAnuencia() {
		TipoAnuencia tipoAnuencia = new TipoAnuencia();
		tipoAnuencia.setActivo(true);
		
		List<TipoAnuencia> listTipoAnuencia = tipoAnuenciaRepository.findAll(Example.of(tipoAnuencia));

		return anuenciaMapperImpl.mapListTipoAnuencia(listTipoAnuencia);
	}

	/**
	 * Metodo que devuelve una anuencia apartir de un Id
	 */
	@Override
	@Transactional
	public AnuenciaDto getAnuenciaById(Long id) {
		System.out.println("new Date en getAnuencia:" + new Date());
		Optional<Anuencia> anuencia = anuenciaRepository.findById(id);

		// this.recalculoTotal(anuencia.get());
		return anuenciaMapperImpl.mapAnuencia(anuencia.get());
	}
	
	@Override
	@Transactional
	public AnuenciaDto getAnuenciaByHash(String id_anuencia) {
		Optional<Anuencia> anuencia = anuenciaRepository.findByHashCadenaOriginalOrHashCadenaOriginalOficio(id_anuencia,id_anuencia);
		
		if (!anuencia.isPresent()) {
			throw new RuntimeException("La informacion consultada no se puede verificar -> " + id_anuencia);
		} else if(anuencia.get().getActivo() == false) {
			throw new RuntimeException("La informacion consultada no se puede verificar -> " + id_anuencia);
		}
		
		/*if (!anuencia.getEstatusAnuencia().getCodigo().equals(EstatusAnuencia.AUTORIZADA)
				&& !anuencia.getEstatusAnuencia().getCodigo().equals(EstatusAnuencia.FINALIZADA)) {
			throw new RuntimeException("La informacion consultada no se puede verificar -> " + anuencia.getHashCadenaOriginal());
		}*/
		
		return anuenciaMapperImpl.mapAnuencia(anuencia.get());
	}

	/**
	 * Método que hace la conversion de una AnuenciaDto a una Anuencia
	 *
	 * @param anuenciaDto
	 * @return Anuencia
	 */
	@Transactional
	public Anuencia convertEntity(AnuenciaDto anuenciaDto) {
		User usuarioValida = null;
		User usuarioEnlace = null;
		User usuarioAutoriza = null;

		Optional<Proceso> proceso = procesoRepository.findById(anuenciaDto.getProceso().getId());

		if (!proceso.isPresent()) {
			throw new RuntimeException("No se encontró el proceso => " + anuenciaDto.getProceso().getId());
		}

		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository
				.findById(anuenciaDto.getEstatusAnuenciaDto().getId());

		if (!estatus.isPresent()) {
			throw new RuntimeException(
					"No se encontró el estatus de la anuencia => " + anuenciaDto.getEstatusAnuenciaDto().getId());
		}

		Optional<TipoAnuencia> tipoAnuencia = tipoAnuenciaRepository.findById(anuenciaDto.getTipoAnuenciaDto().getId());

		if (!tipoAnuencia.isPresent()) {
			throw new RuntimeException(
					"No se encontró el tipo de la anuencia => " + anuenciaDto.getTipoAnuenciaDto().getId());
		}

		Optional<CatalogoEntidades> catEntidades = catalogoEntidadesRepository
				.findById(anuenciaDto.getCatalogoEntidadesDto().getId());

		if (!catEntidades.isPresent()) {
			throw new RuntimeException(
					"No se encontró la entidad de la anuencia  => " + anuenciaDto.getCatalogoEntidadesDto().getId());
		}

		Optional<CatalogoAreaAdministrativa> catAreaAdmin = catAreaAdminRepository
				.findById(anuenciaDto.getCatalogoAreaAdministrativaDto().getId());

		if (!catAreaAdmin.isPresent()) {
			throw new RuntimeException("No se encontró el area administrativa de la anuencia  => "
					+ anuenciaDto.getCatalogoAreaAdministrativaDto().getId());
		}

		if (anuenciaDto.getUsuarioEnlace() != null) {
			usuarioEnlace = userRepository.findByUsuario(anuenciaDto.getUsuarioEnlace());

			if (usuarioEnlace == null) {
				throw new RuntimeException("No se encontró el usuario enlace  => " + anuenciaDto.getUsuarioEnlace());
			}
		}

		User usuarioSolicitante = userRepository.findByUsuario(anuenciaDto.getUsuarioSolicitante());

		if (usuarioSolicitante == null) {
			throw new RuntimeException(
					"No se encontró el usuario solicitante  => " + anuenciaDto.getUsuarioSolicitante());
		}

		if (anuenciaDto.getUsuarioAutorizaAnuencia() != null) {
			usuarioAutoriza = userRepository.findByUsuario(anuenciaDto.getUsuarioAutorizaAnuencia());

			if (usuarioAutoriza == null) {
				throw new RuntimeException(
						"No se encontró el usuario Autoriza  => " + anuenciaDto.getUsuarioAutorizaAnuencia());
			}
		}

		if (anuenciaDto.getUsusarioValidaAnuencia() != null) {
			usuarioValida = userRepository.findByUsuario(anuenciaDto.getUsusarioValidaAnuencia());

			if (usuarioValida == null) {
				throw new RuntimeException(
						"No se encontró el usuario Valida  => " + anuenciaDto.getUsusarioValidaAnuencia());
			}
		}

		return anuenciaMapperImpl.populateAnuencia(anuenciaDto, proceso.get(), estatus.get(), tipoAnuencia.get(),
				catEntidades.get(), catAreaAdmin.get(), usuarioEnlace, usuarioSolicitante, usuarioAutoriza,
				usuarioValida);
	}
	@Override
	@Transactional
	public AnuenciaDto generarHashAnuencia(long id_anuencia, AnuenciaDto anuenciaDto) {
		AnuenciaDto anuenciaResultado = new AnuenciaDto();		

		Optional<Anuencia> anuenciaUpdate = anuenciaRepository.findById(id_anuencia);

		if (!anuenciaUpdate.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia => " + id_anuencia);
		}
		
		// obtener folio de numero de oficio.
		if(anuenciaUpdate.get().getNumeroOficioRespuestaAnuencia() == null ) {
			String numeroOficioRespuestaAnuencia = this.foliacionServiceImpl
					.obtenerFolioRespuesta(anuenciaUpdate.get());
			
			anuenciaUpdate.get().setNumeroOficioRespuestaAnuencia(numeroOficioRespuestaAnuencia);
			
			String folioCambio = numeroOficioRespuestaAnuencia.replace("/DGEITIC", "");
			anuenciaUpdate.get().setFolioOficioRespuesta(folioCambio);			
		}
					
		anuenciaUpdate.get().setFechaOficioRespuestaAnuencia(new Date());
		anuenciaUpdate.get().setFechaAutorizacionAnuencia(new Date());
		anuenciaRepository.save(anuenciaUpdate.get());
		
		String cadenaOriginal = anuenciaUpdate.get().getCadenaOriginalTemp();
		String cadenaOriginalOficio = anuenciaUpdate.get().getCadenaOriginalOficioTemp();
		String subCadenaOriginal = "";
				
		List<AnuenciaDocumentorequeridoDto> anuenciaDoctos = anuenciaDocumentoServiceImpl.getAnuenciasDocumentosRequeridos(id_anuencia,null);
		List<AnuenciaLoteDto> anuenciaLoteDoctos = anuenciaLoteServiceImpl.getLotesByIdAnuencia(id_anuencia);
		
		if (anuenciaDoctos.size()>0) {			
			Iterator <AnuenciaDocumentorequeridoDto> it1 = anuenciaDoctos.iterator();
			while (it1.hasNext()) {
				AnuenciaDocumentorequeridoDto doct = it1.next();
				if (doct.getAnuenciaDocumentoDtos().size()>0) {
					Iterator <AnuenciaDocumentoDto> it2 = doct.getAnuenciaDocumentoDtos().iterator();
					while (it2.hasNext()) {
						AnuenciaDocumentoDto doct2 = it2.next();
						if (doct2.getHashDocumento() != null && doct2.getHashDocumento() != "")
						  subCadenaOriginal = subCadenaOriginal + doct2.getHashDocumento() + "|";
					}
				}
			}
		}
		
		if (anuenciaLoteDoctos.size()>0) {
			Iterator <AnuenciaLoteDto> it1 = anuenciaLoteDoctos.iterator();
			while (it1.hasNext()) {
				AnuenciaLoteDto doct = it1.next();
				if (doct.getSubCategoria().getDocumentosRequeridos() != null) {
					if (doct.getSubCategoria().getDocumentosRequeridos().size()>0) {
					    Iterator<SubCategoriaDocumentoRequeridoDto> it2 = doct.getSubCategoria().getDocumentosRequeridos().iterator();
					    while (it2.hasNext()) {
					    	SubCategoriaDocumentoRequeridoDto doct2 = it2.next();
					    	if (doct2.getSubCategoriaDocumentoDtos().size()>0) {
					    		Iterator<SubCategoriaDocumentoDto> it3 = doct2.getSubCategoriaDocumentoDtos().iterator();
					    		while (it3.hasNext()) {
					    			SubCategoriaDocumentoDto doct3 = it3.next();
					    			if (doct3.getHashDocumento() != null && doct3.getHashDocumento() != "")
					    			   subCadenaOriginal= subCadenaOriginal + doct3.getHashDocumento() + "|";
					    		}
					    	}
					    }
					}
				}
			}
		}
		
		//System.out.println("cadenaOriginal-1:"+cadenaOriginal);
		//System.out.println("subcadenaOriginal:"+subCadenaOriginal);
		
		if(subCadenaOriginal!= "" & subCadenaOriginal != null) {
		  cadenaOriginal = cadenaOriginal + "|" +subCadenaOriginal + "|";
		  cadenaOriginalOficio = cadenaOriginalOficio + "|" + subCadenaOriginal + "|";
		}
		else {
		  cadenaOriginal = cadenaOriginal + "||";
		  cadenaOriginalOficio = cadenaOriginalOficio + "||";
		}
		
		//System.out.println("cadenaOriginal-2:"+cadenaOriginal);
		
		String hashCadena = "";	
		String hashCadenaOficio = "";
		try {
			hashCadena = generaHash.obtenerHashCadena(cadenaOriginal,SHA1);
			hashCadenaOficio = generaHash.obtenerHashCadena(cadenaOriginalOficio, SHA1);
			//System.out.println("hashCadena:"+hashCadena);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		anuenciaUpdate.get().setCadenaOriginal(cadenaOriginal);
		anuenciaUpdate.get().setHashCadenaOriginal(hashCadena);		
		anuenciaUpdate.get().setCadenaOriginalOficio(cadenaOriginalOficio);
		anuenciaUpdate.get().setHashCadenaOriginalOficio(hashCadenaOficio);
		
		anuenciaRepository.save(anuenciaUpdate.get());
		
		anuenciaResultado = anuenciaMapperImpl.mapAnuencia(anuenciaUpdate.get());

		return anuenciaResultado;
	}

	@Override
	@Transactional
	public AnuenciaDto calificarAnuencia(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario) {
		// TODO Auto-generated method stub
		AnuenciaDto anuenciaResultado = new AnuenciaDto();
		User usuarioValida = userRepository.findByUsuario(codigoUsuario);

		Optional<Anuencia> anuenciaUpdate = anuenciaRepository.findById(id_anuencia);

		if (!anuenciaUpdate.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia => " + id_anuencia);
		}

		Optional<EstatusAnuencia> estatusCalificada = estatusAnuenciaRepository
				.findByCodigo(EstatusAnuencia.CALIFICADA);

		Optional<EstatusAnuencia> estatusPreValidada = estatusAnuenciaRepository
				.findByCodigo(EstatusAnuencia.PRE_VALIDADA);

		Optional<EstatusAnuencia> estatusRechazada = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.RECHAZADA);

		if (!estatusCalificada.isPresent()) {
			throw new RuntimeException("No se encontr� el estatus de la anuencia => " + EstatusAnuencia.CALIFICADA);
		}

		if (!estatusPreValidada.isPresent()) {
			throw new RuntimeException("No se encontr� el estatus de la anuencia => " + EstatusAnuencia.PRE_VALIDADA);
		}

		if (!estatusRechazada.isPresent()) {
			throw new RuntimeException("No se encontr� el estatus de la anuencia => " + EstatusAnuencia.RECHAZADA);
		}

		anuenciaUpdate.get().setCumpleDocumentos(anuenciaDto.getCumpleDocumentos());
		anuenciaUpdate.get().setCumpleLineamientos(anuenciaDto.getCumpleLineamientos());
		anuenciaUpdate.get().setCumplePrecioMercado(anuenciaDto.getCumplePrecioMercado());
		anuenciaUpdate.get().setCumpleFactibilidad(anuenciaDto.getCumpleFactibilidad());
		anuenciaUpdate.get().setAutorizacionPresupuesto(anuenciaDto.getAutorizacionPresupuesto());
		anuenciaUpdate.get().setObservacionAutorizacion(anuenciaDto.getObservacionAutorizacion());

		if (anuenciaUpdate.get().getPreValidacion()) {
			if (!anuenciaDto.getCumpleDocumentos() || !anuenciaDto.getCumpleLineamientos()
					|| !anuenciaDto.getCumplePrecioMercado() || !anuenciaDto.getCumpleFactibilidad()) {
				anuenciaUpdate.get().setEstatusAnuencia(estatusRechazada.get());
			} else {
				anuenciaUpdate.get().setEstatusAnuencia(estatusPreValidada.get());
				anuenciaUpdate.get().setPreValidacion(false);
			}
		} else {
			anuenciaUpdate.get().setEstatusAnuencia(estatusCalificada.get());
		}

		anuenciaUpdate.get().setUsuarioValidaAnuencia(usuarioValida);

		anuenciaRepository.save(anuenciaUpdate.get());

		// this.recalculoTotal(anuenciaUpdate.get());
		//pendiente liberar prod
		this.generarHashAnuencia(id_anuencia, anuenciaDto);

		anuenciaResultado = anuenciaMapperImpl.mapAnuencia(anuenciaUpdate.get());

		return anuenciaResultado;
	}
	
	@Override
	@Transactional
	public AnuenciaDto validarParaFirma(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario) {
		AnuenciaDto anuenciaResultado = new AnuenciaDto();
		User usuarioValidaFirma = userRepository.findByUsuario(codigoUsuario);

		Optional<Anuencia> anuenciaUpdate = anuenciaRepository.findById(id_anuencia);

		if (!anuenciaUpdate.isPresent()) {
			throw new RuntimeException("No se encontr� la anuencia => " + id_anuencia);
		}
		
		Optional<EstatusAnuencia> estatusParaFirma = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.FIRMA_DICTAMEN);
		anuenciaUpdate.get().setEstatusAnuencia(estatusParaFirma.get());
				
		anuenciaUpdate.get().setUsuarioValidaFirma(usuarioValidaFirma);
		anuenciaRepository.save(anuenciaUpdate.get());
		anuenciaResultado = anuenciaMapperImpl.mapAnuencia(anuenciaUpdate.get());

		return anuenciaResultado;
	}
	
	@Override
	@Transactional
	public AnuenciaDto firmarDictamen(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario) {
		AnuenciaDto anuenciaResultado = new AnuenciaDto();
		User usuarioFirmaDictamen = userRepository.findByUsuario(codigoUsuario);

		Optional<Anuencia> anuenciaUpdate = anuenciaRepository.findById(id_anuencia);

		if (!anuenciaUpdate.isPresent()) {
			throw new RuntimeException("No se encontr� la anuencia => " + id_anuencia);
		}
		
		Optional<EstatusAnuencia> estatusParaFirma = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.FIRMA_OFICIO);
		anuenciaUpdate.get().setEstatusAnuencia(estatusParaFirma.get());

		if (anuenciaDto.getSelloDigital() != null) {
			anuenciaUpdate.get().setSelloDigital(anuenciaDto.getSelloDigital());
		}
		
		if (anuenciaDto.getNumeroCertificado() != null) {
			anuenciaUpdate.get().setNumeroCertificado(anuenciaDto.getNumeroCertificado());
		}
		
		anuenciaUpdate.get().setUsuarioFirmaDictamen(usuarioFirmaDictamen);
		anuenciaRepository.save(anuenciaUpdate.get());
		anuenciaResultado = anuenciaMapperImpl.mapAnuencia(anuenciaUpdate.get());

		return anuenciaResultado;
	}

	@Override
	@Transactional
	public AnuenciaDto autorizarAnuencia(long id_anuencia, AnuenciaDto anuenciaDto, String codigoUsuario) {
		PeriodoAdministracion periodoExample = new PeriodoAdministracion();
		
		// TODO Auto-generated method stub
		Optional<PeriodoAdministracion> periodo = periodoAdministracionRepository.findOne(Example.of(periodoExample));
		if (!periodo.isPresent()) {
			throw new RuntimeException("No se encontr� un periodo administrativo");
		}
		
		AnuenciaDto anuenciaResultado = new AnuenciaDto();
		User usuarioAutoriza = userRepository.findByUsuario(codigoUsuario);

		Optional<Anuencia> anuenciaUpdate = anuenciaRepository.findById(id_anuencia);

		if (!anuenciaUpdate.isPresent()) {
			throw new RuntimeException("No se encontr� la anuencia => " + id_anuencia);
		}

		this.reporteServiceImplement.poblarDatosReportes(anuenciaUpdate.get().getId(),
				anuenciaUpdate.get().getEstatusAnuencia().getCodigo());

		Optional<EstatusAnuencia> estatusAutorizada = estatusAnuenciaRepository
				.findByCodigo(EstatusAnuencia.AUTORIZADA);

		Optional<EstatusAnuencia> estatusRechazada = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.RECHAZADA);

		if (!estatusAutorizada.isPresent()) {
			throw new RuntimeException("No se encontr� el estatus de la anuencia => " + EstatusAnuencia.AUTORIZADA);
		}

		if (!estatusRechazada.isPresent()) {
			throw new RuntimeException("No se encontr� el estatus de la anuencia => " + EstatusAnuencia.RECHAZADA);
		}

		anuenciaUpdate.get().setEstatusAnuencia(estatusAutorizada.get());
		if (anuenciaDto.getTipoAnuenciaDto().getCodigo().equals("DICTAMEN") && anuenciaDto.getCumpleDocumentos()
				&& anuenciaDto.getCumpleLineamientos() && anuenciaDto.getCumplePrecioMercado()
				&& anuenciaDto.getCumpleFactibilidad() && anuenciaDto.getAutorizacionPresupuesto()) {

			anuenciaUpdate.get().setEstatusAnuencia(estatusAutorizada.get());
			// autorizacion de presupuesto.

			// obtener folio de numero de oficio.
			if(anuenciaUpdate.get().getNumeroOficioRespuestaAnuencia() == null ) {
				String numeroOficioRespuestaAnuencia = this.foliacionServiceImpl
						.obtenerFolioRespuesta(anuenciaUpdate.get());
				
				anuenciaUpdate.get().setNumeroOficioRespuestaAnuencia(numeroOficioRespuestaAnuencia);
				
				String folioCambio = numeroOficioRespuestaAnuencia.replace("/DGEITIC", "");
				anuenciaUpdate.get().setFolioOficioRespuesta(folioCambio);
			}
			

			// Asignacion de folio de la autirizacion de la anuencia.
			// numeroOficioRespuestaAnuencia

			anuenciaUpdate.get().setFechaOficioRespuestaAnuencia(new Date());
			anuenciaUpdate.get().setFechaAutorizacionAnuencia(new Date());

		} else if (anuenciaDto.getTipoAnuenciaDto().getCodigo().equals("VISTOBUENO")
				&& anuenciaDto.getCumpleDocumentos() && anuenciaDto.getCumpleLineamientos()
				&& anuenciaDto.getCumplePrecioMercado() && anuenciaDto.getCumpleFactibilidad()) {

			anuenciaUpdate.get().setEstatusAnuencia(estatusAutorizada.get());
			// autorizacion de presupuesto.
			
			if(anuenciaUpdate.get().getNumeroOficioRespuestaAnuencia() == null) {
				// obtener folio de numero de oficio.
				String numeroOficioRespuestaAnuencia = this.foliacionServiceImpl
						.obtenerFolioRespuesta(anuenciaUpdate.get());
				
				anuenciaUpdate.get().setNumeroOficioRespuestaAnuencia(numeroOficioRespuestaAnuencia);
				
				String folioCambio = numeroOficioRespuestaAnuencia.replace("/DGEITIC", "");
				anuenciaUpdate.get().setFolioOficioRespuesta(folioCambio);
			}


			// Asignacion de folio de la autirizacion de la anuencia.
			// numeroOficioRespuestaAnuencia
			anuenciaUpdate.get().setFechaOficioRespuestaAnuencia(new Date());
			anuenciaUpdate.get().setFechaAutorizacionAnuencia(new Date());

		} else {
			anuenciaUpdate.get().setEstatusAnuencia(estatusRechazada.get());
		}

		anuenciaUpdate.get().setUsuarioAutorizaAnuencia(usuarioAutoriza);

		// se actualiza el campo obseracion autorizacion en caso de que se haya
		// realizado alguna observacion.
		if (anuenciaDto.getObservacionAutorizacion() != null) {
			anuenciaUpdate.get().setObservacionAutorizacion(anuenciaDto.getObservacionAutorizacion());
		}
		
		Map<String, String> reporte = new HashMap<String, String>();
		Map<String, String> reporteOficio = new HashMap<String, String>();
		
		try {
			reporte = reporteServiceImpl.getReporte(anuenciaUpdate.get().getId(), null, null, false);
			reporteOficio = reporteServiceImpl.getReporteOficios(anuenciaUpdate.get().getId(), null, false);
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
		byte[] sha512 = DigestUtils.sha512(reporte.toString());
		byte[] sha512Oficio = DigestUtils.sha512(reporteOficio.toString());
		String rsa2048Base64 = null;
		String rsa2048Base64Oficio = null;
		
		
		if(periodo.get().getLlavePublica() != null) {
			PublicKey key = getPublicKey(periodo.get().getLlavePublica());
			PrivateKey keyPrivate = getPrivateKey(periodo.get().getLlavePrivada());
			//Encrypt the content
			try {
				rsa2048Base64 = encrypt(sha512, key);
				rsa2048Base64Oficio = encrypt(sha512Oficio, key);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("RSA => " + rsa2048Base64);
			try {
				System.out.println("Decoded => " + decrypt(rsa2048Base64, keyPrivate));
				System.out.println("DecodedOficio => " + decrypt(rsa2048Base64Oficio, keyPrivate));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else {
			//First generate a public/private key pair
			KeyPair pair = null;
			try {
				pair = generateKeyPair();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			//Encrypt the content
			try {
				rsa2048Base64 = encrypt(sha512, pair.getPublic());
				rsa2048Base64Oficio = encrypt(sha512Oficio, pair.getPublic());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("RSA => " + rsa2048Base64);
			System.out.println("RSAOficio => " + rsa2048Base64Oficio);
			try {
				System.out.println("Decoded => " + decrypt(rsa2048Base64, pair.getPrivate()));
				System.out.println("DecodedOficio => " + decrypt(rsa2048Base64Oficio, pair.getPrivate()));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			periodo.get().setLlavePrivada(java.util.Base64.getEncoder().encodeToString(pair.getPrivate().getEncoded()));
			periodo.get().setLlavePublica(java.util.Base64.getEncoder().encodeToString(pair.getPublic().getEncoded()));
			periodoAdministracionRepository.save(periodo.get());
		}
		
		anuenciaUpdate.get().setSelloDigital(rsa2048Base64);
		anuenciaUpdate.get().setSelloDigitalOficio(rsa2048Base64Oficio);

		anuenciaRepository.save(anuenciaUpdate.get());

		// this.recalculoTotal(anuenciaUpdate.get());

		anuenciaResultado = anuenciaMapperImpl.mapAnuencia(anuenciaUpdate.get());

		return anuenciaResultado;
	}

	@Override
	@Transactional
	public ProcesoDto afectarEstatusAnuencia(long id_anuencia, ProcesoNodoDto actividad, String codigoUsuario) {
		// TODO Hacer una actualizacion dinamica del estatus de dependiendo del codigo
		// de la actividad y realizar la actividad
		Optional<EstatusAnuencia> estatus = null;

		Optional<Anuencia> anuencia = anuenciaRepository.findById(id_anuencia);

		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia => " + id_anuencia);
		}

		switch (actividad.getNodoDto().getCodigo()) {
		case Actividad.ENVIO_SOLICITUD:
			estatus = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.ENVIADA);
			// String numeroSolicitud = this.foliacionServiceImpl.obtenerFoliacion(
			// anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN) ?
			// FOLIO_SOLICITUD_DICTAMEN
			// : FOLIO_SOLICITUD_VISTOBUENO);
			// // Asignacion de foliacion de la solicitud.
			// anuencia.get().setNumeroSolicitud(numeroSolicitud);
			// this.reporteServiceImplement.grabarConCopia(anuencia.get().getId(),
			// anuencia.get().getUsuarioSolicitante().getUsuario());
			this.reporteServiceImplement.poblarDatosReportes(anuencia.get().getId(),
					anuencia.get().getEstatusAnuencia().getCodigo());
			break;

		case Actividad.ENVIO_SOLICITUD_VALIDADOR:
			estatus = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.ENVIADA);

			// String numeroSolicitudV = this.foliacionServiceImpl.obtenerFoliacion(
			// anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN) ?
			// FOLIO_SOLICITUD_DICTAMEN
			// : FOLIO_SOLICITUD_VISTOBUENO);
			// // Asignacion de foliacion de la solicitud.
			// anuencia.get().setNumeroSolicitud(numeroSolicitudV);

			// Poblar los datos de la solicitud
			this.reporteServiceImplement.poblarDatosReportes(anuencia.get().getId(),
					anuencia.get().getEstatusAnuencia().getCodigo());

			break;

		case Actividad.RECEPCION_SOLICITUD:
			estatus = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.RECIBIDA);

			this.reporteServiceImplement.poblarDatosReportes(anuencia.get().getId(),
					anuencia.get().getEstatusAnuencia().getCodigo());
			break;

		case Actividad.VALIDACION_SOLICITUD:
			estatus = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.EN_VALIDACION);

			this.reporteServiceImplement.poblarDatosReportes(anuencia.get().getId(),
					anuencia.get().getEstatusAnuencia().getCodigo());
			break;

		default:
			break;
		}

		if (!estatus.isPresent()) {
			throw new RuntimeException("No se encontr� el estatus => " + actividad.getNodoDto().getCodigo());
		}

		anuencia.get().setEstatusAnuencia(estatus.get());
		anuenciaRepository.save(anuencia.get());

		return procesoService.realizarActividad(actividad, codigoUsuario);
	}

	@Override
	public Integer countByEstatus(String codigoEstatus, String usuario) {
		// TODO Auto-generated method stub
		Integer cuenta = 0;
		Map<String, Object> tipoUsuario = new HashMap<>();
		tipoUsuario.put("isSolicitante", false);
		tipoUsuario.put("isSolicitanteEnte", false);

		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository.findByCodigo(codigoEstatus);

		if (!estatus.isPresent()) {
			throw new RuntimeException("No se encontró el estatus -> " + codigoEstatus);
		}

		User usuarioConsulta = userRepository.findByUsuario(usuario);

		if (usuarioConsulta != null) {
			if (usuarioConsulta.getRol() != null && usuarioConsulta.getRol().size() > 0) {
				usuarioConsulta.getRol().forEach(rol -> {
					if (rol.getCodigo().equals("ROL_SOLICITANTE")) {
						tipoUsuario.put("isSolicitante", true);
					}
				});
				usuarioConsulta.getRol().forEach(rol -> {
					if (rol.getCodigo().equals("ROL_SOLICITANTE_ENTE_PUBLICO")) {
						tipoUsuario.put("isSolicitanteEnte", true);
					}
				});
			}
		}

		if ((boolean) tipoUsuario.get("isSolicitanteEnte")) {
			cuenta = anuenciaRepository.countByEstatusAnuenciaAndCatalogoEntidade(estatus.get(),
					usuarioConsulta.getAreaAdministrativa().getCatalogoEntidades());
		}
		else if ((boolean) tipoUsuario.get("isSolicitante")) {
			cuenta = anuenciaRepository.countByEstatusAnuenciaAndCatalogoEntidadeAndUsuarioSolicitante(estatus.get(),
					usuarioConsulta.getAreaAdministrativa().getCatalogoEntidades(), usuarioConsulta);
		} else {
			cuenta = anuenciaRepository.countByEstatusAnuencia(estatus.get());
		}

		return cuenta;
	}

	@Override
	public List<BandejaAnuencia> findByEstatusSql(String codigoEstatus, String codigoEntidad, String usuario){
		Map<String, Object> tipoUsuario = new HashMap<>();
		tipoUsuario.put("isSolicitante", false);
		tipoUsuario.put("isSolicitanteEnte", false);
		
		User usuarioConsulta = userRepository.findByUsuario(usuario);		
		
		if (usuarioConsulta != null) {
			if (usuarioConsulta.getRol() != null && usuarioConsulta.getRol().size() > 0) {
				usuarioConsulta.getRol().forEach(rol -> {
					if (rol.getCodigo().equals("ROL_SOLICITANTE")) {
						tipoUsuario.put("isSolicitante", true);
					}
				});
				usuarioConsulta.getRol().forEach(rol -> {
					if (rol.getCodigo().equals("ROL_SOLICITANTE_ENTE_PUBLICO")) {
						tipoUsuario.put("isSolicitanteEnte", true);
					}
				});
			}
		}

		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository.findByCodigo(codigoEstatus);		
		if (!estatus.isPresent()) {
			throw new RuntimeException("No se encontró el estatus -> " + codigoEstatus);
		}
		
		Optional<CatalogoEntidades> catalogoEntidad = catalogoEntidadesRepository.findByCodigo(codigoEntidad);
		
		String sql=" SELECT a.cve_anuencia id, ta.codigo_tipo_anuencia codigoTipoAnuencia, ea.codigo_estatus_anuencia codigoEstatusAnuencia, " +
	            "	        ea.formatosalida_estatus_anuencia formatoSalidaEstatusAnuencia, a.fecha_solicitud_anuencia fechaSolicitud, a.cve_usuario_solicitante, " +
				"			a.pre_validacion preValidacion, a.justificacion_anuencia justificacion, " +
				"			a.numero_lote_anuencia cantidadLotesAnuencia, a.monto_anuencia montoTotalAnuencia," +
				"           ta.formatosalida_tipo_anuencia formatoSalidaTipoAnuencia, " +
				"           ce.formatosalida_entidad formatoSalidaEntidad, " +
				"           ac.num_oficio_respuesta_anuencia numeroOficioRespuestaAnuencia, " +
				"			u.usuario usuarioSolicitante, a.fecha_ultimo_movimiento fechaMovimiento, coalesce(po.cuenta,0) cuentaObservacion " +
				"      FROM anuencias a " + 
				"     inner join tipo_anuencia ta on ta.cve_tipo_anuencia = a.cve_tipo_anuencia " + 
				"     inner join estatus_anuencia ea on ea.cve_estatus_anuencia = a.cve_estatus_anuencia " + 
				"     inner join cat_entidad ce on ce.cve_entidad = a.cve_entidad_solicitante " +
				"	  left join anuencia_complemento ac on ac.cve_anuencia = a.cve_anuencia " +		
				"     left join seguridad.usuario u on u.id = a.cve_usuario_solicitante " +
				"     left join (select count(0) cuenta, p3.idproceso from procesonodo p3, anuencias a3 where  p3.idnodo = 35 and  p3.idproceso = a3.id_proceso and  a3.cve_estatus_anuencia in (7,8) group by p3.idproceso) po on po.idproceso = a.id_proceso " 
				;
				
		if (catalogoEntidad.isPresent()) {			
			//buscar por estatus, entidad y usuario
			sql = sql + " WHERE ea.codigo_estatus_anuencia = '" + codigoEstatus + "'";
			sql = sql + "   AND ce.codigo_entidad = '" + codigoEntidad + "'";
			if (!(boolean) tipoUsuario.get("isSolicitanteEnte")) {
				sql = sql + "   AND u.usuario = '" + usuario + "'";
			}
		}else {
			//buscar por estatus			
			sql = sql + " WHERE ea.codigo_estatus_anuencia = '" + codigoEstatus + "'"; 
		}
		
		
		Query nativeQuery = em.createNativeQuery(sql, Tuple.class);
	
		List<Tuple> tuples = nativeQuery.getResultList();
		return tuples.stream()
            .map(t -> new BandejaAnuencia(t.get("id", Integer.class).longValue(), t.get("codigoTipoAnuencia", String.class), t.get("codigoEstatusAnuencia", String.class), 
            		t.get("numeroOficioRespuestaAnuencia", String.class),  t.get("fechaSolicitud", Date.class), t.get("formatoSalidaEntidad", String.class), t.get("formatoSalidaTipoAnuencia", String.class),
            		t.get("usuarioSolicitante", String.class), t.get("cantidadLotesAnuencia", Integer.class), t.get("montoTotalAnuencia", BigDecimal.class),            		
            		t.get("preValidacion", Short.class), t.get("justificacion", String.class), t.get("formatoSalidaEstatusAnuencia", String.class), t.get("fechaMovimiento", Date.class),
            		(BigInteger) t.get("cuentaObservacion") ))
            .collect(Collectors.toList());		 
	}
	
	@Override
	public List<AnuenciaDto> findByEstatus(String codigoEstatus, String codigoEntidad, String usuario) {
		List<Anuencia> listAnuencia = new ArrayList<>();
		
		User usuarioConsulta = userRepository.findByUsuario(usuario);		

		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository.findByCodigo(codigoEstatus);

		if (!estatus.isPresent()) {
			throw new RuntimeException("No se encontró el estatus -> " + codigoEstatus);
		}

		Optional<CatalogoEntidades> catalogoEntidad = catalogoEntidadesRepository.findByCodigo(codigoEntidad);

		if (catalogoEntidad.isPresent()) {
			listAnuencia = anuenciaRepository.findByEstatusAnuenciaAndCatalogoEntidadeAndUsuarioSolicitante(estatus.get(),
					catalogoEntidad.get(), usuarioConsulta);
		} else {
			listAnuencia = anuenciaRepository.findByEstatusAnuencia(estatus.get());
		}

		// this.recalculoTotales(listAnuencia);

		return anuenciaMapperImpl.mapListAnuencia(listAnuencia);
	}
	
	

	@Override
	public List<BandejaAnuencia> findByEntidadSql(Long idEntidad, String usuario){
		Map<String, Object> tipoUsuario = new HashMap<>();
		tipoUsuario.put("isSolicitante", false);
		tipoUsuario.put("isSolicitanteEnte", false);
		
		User usuarioConsulta = userRepository.findByUsuario(usuario);				
		
		if (usuarioConsulta == null) {
			throw new RuntimeException("No se encontr� el usuario: " + usuario);
		}
		
		if (usuarioConsulta != null) {
			if (usuarioConsulta.getRol() != null && usuarioConsulta.getRol().size() > 0) {
				usuarioConsulta.getRol().forEach(rol -> {
					if (rol.getCodigo().equals("ROL_SOLICITANTE")) {
						tipoUsuario.put("isSolicitante", true);
					}
				});
				usuarioConsulta.getRol().forEach(rol -> {
					if (rol.getCodigo().equals("ROL_SOLICITANTE_ENTE_PUBLICO")) {
						tipoUsuario.put("isSolicitanteEnte", true);
					}
				});
			}
		}

		Optional<CatalogoEntidades> catalogoEntidad = catalogoEntidadesRepository.findById(idEntidad);

		if (!catalogoEntidad.isPresent()) {
			throw new RuntimeException("No se encontro la entidad con id -> " + idEntidad);
		}
				
		String sql=" SELECT a.cve_anuencia id, ta.codigo_tipo_anuencia codigoTipoAnuencia, ea.codigo_estatus_anuencia codigoEstatusAnuencia, " +
	            "	        ea.formatosalida_estatus_anuencia formatoSalidaEstatusAnuencia, a.fecha_solicitud_anuencia fechaSolicitud, a.cve_usuario_solicitante, " +
				"			a.pre_validacion preValidacion, a.justificacion_anuencia justificacion, " +
				"			a.numero_lote_anuencia cantidadLotesAnuencia, a.monto_anuencia montoTotalAnuencia," +
				"           ta.formatosalida_tipo_anuencia formatoSalidaTipoAnuencia, " +
				"           ce.formatosalida_entidad formatoSalidaEntidad, " +
				"           ac.num_oficio_respuesta_anuencia numeroOficioRespuestaAnuencia, " +
				"			u.usuario usuarioSolicitante, a.fecha_ultimo_movimiento fechaMovimiento, coalesce(po.cuenta,0) cuentaObservacion " +
				"      FROM anuencias a " + 
				"     inner join tipo_anuencia ta on ta.cve_tipo_anuencia = a.cve_tipo_anuencia " + 
				"     inner join estatus_anuencia ea on ea.cve_estatus_anuencia = a.cve_estatus_anuencia " + 
				"     inner join cat_entidad ce on ce.cve_entidad = a.cve_entidad_solicitante " +
				"	  left join anuencia_complemento ac on ac.cve_anuencia = a.cve_anuencia " +		
				"     left join seguridad.usuario u on u.id = a.cve_usuario_solicitante " +
				"	  left join (select count(0) cuenta, p3.idproceso from procesonodo p3, anuencias a3 where  p3.idnodo = 35 and  p3.idproceso = a3.id_proceso and  a3.cve_estatus_anuencia in (7,8) group by p3.idproceso) po on po.idproceso = a.id_proceso ";		
		
			//buscar por entidad y usuario
			sql = sql + " WHERE ce.codigo_entidad = '" + catalogoEntidad.get().getCodigo() + "'";
			if (!(boolean) tipoUsuario.get("isSolicitanteEnte")) {
				sql = sql + "   AND u.usuario = '" + usuario + "'";		
			}
			
			
		Query nativeQuery = em.createNativeQuery(sql, Tuple.class);
	
		List<Tuple> tuples = nativeQuery.getResultList();
		return tuples.stream()
            .map(t -> new BandejaAnuencia(t.get("id", Integer.class).longValue(), t.get("codigoTipoAnuencia", String.class), t.get("codigoEstatusAnuencia", String.class), 
            		t.get("numeroOficioRespuestaAnuencia", String.class),  t.get("fechaSolicitud", Date.class), t.get("formatoSalidaEntidad", String.class), t.get("formatoSalidaTipoAnuencia", String.class),
            		t.get("usuarioSolicitante", String.class), t.get("cantidadLotesAnuencia", Integer.class), t.get("montoTotalAnuencia", BigDecimal.class),            		
            		t.get("preValidacion", Short.class), t.get("justificacion", String.class), t.get("formatoSalidaEstatusAnuencia", String.class),t.get("fechaMovimiento", Date.class),
            		(BigInteger) t.get("cuentaObservacion") ))
            .collect(Collectors.toList());		 
	}
	
	
	@Override
	public List<AnuenciaDto> findByEntidad(Long idEntidad, String usuario) {
		
	User usuarioConsulta = userRepository.findByUsuario(usuario);
		
		if (usuarioConsulta == null) {
			throw new RuntimeException("No se encontr� el usuario: " + usuario);
		}

		Optional<CatalogoEntidades> catalogoEntidad = catalogoEntidadesRepository.findById(idEntidad);

		if (!catalogoEntidad.isPresent()) {
			throw new RuntimeException("No se encontro la entidad con id -> " + idEntidad);
		}

		List<Anuencia> listAnuencia = anuenciaRepository.findByCatalogoEntidadeAndUsuarioSolicitante(catalogoEntidad.get(), usuarioConsulta);

		// this.recalculoTotales(listAnuencia);

		return anuenciaMapperImpl.mapListAnuencia(listAnuencia);
	}

	@Override
	@Transactional
	public AnuenciaDto cloneVistoBuenoToDictamenTecnico(Long idAnuencia, Long idProceso) {
		// TODO Auto-generated method stub
		Optional<Anuencia> anuenciaConsulta = anuenciaRepository.findById(idAnuencia);
		Optional<TipoAnuencia> tipo = tipoAnuenciaRepository.findByCodigo(TipoAnuencia.DICTAMEN);
		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository.findByCodigo(EstatusAnuencia.EN_CAPTURA);
		Optional<Proceso> proceso = procesoRepository.findById(idProceso);

		if (!proceso.isPresent()) {
			throw new RuntimeException("No se encontr� el proceso -> " + idProceso);
		}

		if (!anuenciaConsulta.isPresent()) {
			throw new RuntimeException("No se encontr� la anuencia -> " + idAnuencia);
		}

		if (!anuenciaConsulta.get().getTipoAnuencia().getCodigo().equals(TipoAnuencia.VISTOBUENO)) {
			throw new RuntimeException("No se pudo obtener el Visto Bueno -> " + idAnuencia);
		}

		if (!anuenciaConsulta.get().getEstatusAnuencia().getCodigo().equals(EstatusAnuencia.AUTORIZADA)
				&& !anuenciaConsulta.get().getEstatusAnuencia().getCodigo().equals(EstatusAnuencia.FINALIZADA)) {
			throw new RuntimeException("Creaci�n de Dictamen no Autorizado -> " + idAnuencia);
		}

		Anuencia dictamenTecnico = new Anuencia();

		dictamenTecnico = (Anuencia) anuenciaConsulta.get().clone();

		dictamenTecnico.setId(null);
		dictamenTecnico.setFechaSolicitud(new Date());
		dictamenTecnico.setTipoAnuencia(tipo.get());
		dictamenTecnico.setEstatusAnuencia(estatus.get());
		dictamenTecnico.setLotes(null);
		dictamenTecnico.setConCopias(null);
		dictamenTecnico.setProceso(proceso.get());
		//dictamenTecnico.setNumeroAnuencia(null);
		dictamenTecnico.setNumeroAnuencia(anuenciaRepository.getNumeroAnuencia());

		/* Datos de validacion */
		dictamenTecnico.setCumpleDocumentos(null);
		dictamenTecnico.setCumpleFactibilidad(null);
		dictamenTecnico.setCumpleLineamientos(null);
		dictamenTecnico.setCumplePrecioMercado(null);

		dictamenTecnico.setAutorizacionPresupuesto(null);

		/* Datos generales */
		dictamenTecnico.setNumeroOficioSolicitud(null);
		dictamenTecnico.setFechaOficioSolicitud(null);
		dictamenTecnico.setFechaRecepcionOfiSolicitud(null);

		dictamenTecnico.setUsuarioAutorizaAnuencia(null);
		dictamenTecnico.setUsuarioValidaAnuencia(null);
		dictamenTecnico.setFechaAutorizacionAnuencia(null);

		dictamenTecnico.setNumeroOficioRespuestaAnuencia(null);
		dictamenTecnico.setFechaOficioRespuestaAnuencia(null);
		dictamenTecnico.setFechaEntregaOficioRespuestaAnuencia(null);
		dictamenTecnico.setNumeroEnviosRevision(null);

		dictamenTecnico.setFinalizada(false);

		anuenciaRepository.save(dictamenTecnico);

		final Long idDictamen = dictamenTecnico.getId();

		this.reporteServiceImplement.poblarDatosReportes(idDictamen, EN_CAPTURA);

		// Clonar los documentos
		List<AnuenciaDocumento> listaDocumentos = this.anuenciaDocumentoRepository
				.findByAnuenciaAndBorrado(anuenciaConsulta.get(), false);

		AnuenciaDocumentoRequerido example = new AnuenciaDocumentoRequerido();
		example.setTipoAnuencia(dictamenTecnico.getTipoAnuencia());

		List<AnuenciaDocumentoRequerido> listaRequeridos = anuenciaDocumentoRequeridoRepository
				.findAll(Example.of(example));

		if (!listaRequeridos.isEmpty()) {
			if (!listaDocumentos.isEmpty()) {
				listaDocumentos.forEach(doc -> {

					listaRequeridos.forEach(requerido -> {
						if (requerido.getDocumento().equals(doc.getDocumentoRequerido().getDocumento())
								&& !(doc.getDocumentoRequerido().getDocumento().getTipo() != null
										&& doc.getDocumentoRequerido().getDocumento().getTipo().getDescripcion()
												.equals(TipoDocumento.DOCUMENTOS_FIRMADOS))) {
							Path rutaArchivoOriginal = Paths.get(AnuenciaHome.pathFileDocumentos)
									.resolve(doc.getRutaDocumento()).toAbsolutePath();
							File archivoOriginal = rutaArchivoOriginal.toFile();
							MultipartFile multipartFile = null;

							try {
								multipartFile = new MockMultipartFile(doc.getDescripcionDocumento(),
										doc.getDescripcionDocumento(), Files.probeContentType(archivoOriginal.toPath()),
										new FileInputStream(archivoOriginal));
								// Files.probeContentType(file.toPath())
							} catch (FileNotFoundException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							} catch (IOException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}

							try {
								anuenciaDocumentoServiceImpl.guardarArchivo(multipartFile, idDictamen,
										requerido.getId(), 0L, null,
										doc.getProveedor() != null ? doc.getProveedor().getId() : 0L,
										doc.getNombreDocumento(), doc.getFechaDocumento(), null, doc.getNumeroCertificado(),
										doc.getSelloDigital(), doc.getNumeroCertificadoOficio(), doc.getSelloDigitalOficio() );
							} catch (Exception e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
					});
				});
			}
		}

		// Clonar los lotes

		anuenciaConsulta.get().getLotes().forEach(lote -> {
			Optional<Anuencia> dictamenConsulta = anuenciaRepository.findById(idDictamen);

			AnuenciaLote newLote = (AnuenciaLote) lote.clone();
			newLote.setId(null);
			newLote.setAnuencia(dictamenConsulta.get());
			newLote.setDocumentos(null);

			anuenciaLoteRepository.save(newLote);

			// Clonar los documentos del lote
			if (!lote.getDocumentos().isEmpty()) {
				lote.getDocumentos().forEach(doc -> {
					Path rutaArchivoOriginal = Paths.get(AnuenciaHome.pathFileDocumentos).resolve(doc.getRuta())
							.toAbsolutePath();
					File archivoOriginal = rutaArchivoOriginal.toFile();
					MultipartFile multipartFile = null;

					try {
						multipartFile = new MockMultipartFile(doc.getDescripcion(), doc.getDescripcion(),
								Files.probeContentType(archivoOriginal.toPath()), new FileInputStream(archivoOriginal));
						// Files.probeContentType(file.toPath())
					} catch (FileNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

					try {
						subCategoriaServiceImpl.subirArchivo(multipartFile, newLote.getId(),
								doc.getSubCategoriaDocumentoRequerido().getId(), 0L, null,
								doc.getProveedor() != null ? doc.getProveedor().getId() : 0L, doc.getNombre(),
								doc.getFecha(), null, null, null, null, null, null);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				});
			}
		});

		// Clonar con copia
		/*
		 * anuenciaConsulta.get().getConCopias().forEach(ccp-> { Optional<Anuencia>
		 * dictamenConsulta = anuenciaRepository.findById(idDictamen);
		 * 
		 * AnuenciaConCopia newCcp = (AnuenciaConCopia) ccp.clone(); newCcp.setId(null);
		 * newCcp.setAnuencia(dictamenConsulta.get());
		 * 
		 * anuenciaConCopiaRepository.save(newCcp); });
		 */

		return anuenciaMapperImpl.mapAnuencia(dictamenTecnico);
	}

	
	@Override
	public List<BandejaAnuencia> searchSql(String fechaInicio, String fechaFin, Long numero, String folio, Long idEstatus,
			Long idTipo, Long idEntidad, Long idusuarioSolicitante, Long idunidadAdministrativa, String descripcion,
			String justificacion, BigDecimal montoInicial, BigDecimal montoFinal, Boolean isSolicitante,
			String fechaAutorizacionInicio, String fechaAutorizacionFin) {
		
		Optional<EstatusAnuencia> estatusConsulta = idEstatus != null ? estatusAnuenciaRepository.findById(idEstatus)
				: null;

		Optional<TipoAnuencia> tipoConsulta = idTipo != null ? tipoAnuenciaRepository.findById(idTipo) : null;

		Optional<CatalogoEntidades> entidadConsulta = idEntidad != null
				? catalogoEntidadesRepository.findById(idEntidad)
				: null;

		Optional<User> usuarioConsulta = idusuarioSolicitante != null ? userRepository.findById(idusuarioSolicitante)
				: null;

		Optional<CatalogoAreaAdministrativa> catAreaAdministrativa = idunidadAdministrativa != null
				? catAreaAdminRepository.findById(idunidadAdministrativa)
				: null;
		
		String sql=" SELECT a.cve_anuencia id, ta.codigo_tipo_anuencia codigoTipoAnuencia, ea.codigo_estatus_anuencia codigoEstatusAnuencia, " +
	            "	        ea.formatosalida_estatus_anuencia formatoSalidaEstatusAnuencia, a.fecha_solicitud_anuencia fechaSolicitud, a.cve_usuario_solicitante ," + 
				"			a.pre_validacion preValidacion, a.justificacion_anuencia justificacion, " +
				"			a.numero_lote_anuencia cantidadLotesAnuencia, a.monto_anuencia montoTotalAnuencia," +
				"           ta.formatosalida_tipo_anuencia formatoSalidaTipoAnuencia, " +
				"           ce.formatosalida_entidad formatoSalidaEntidad, " +
				"           ac.num_oficio_respuesta_anuencia numeroOficioRespuestaAnuencia, " +
				"			u.usuario usuarioSolicitante, a.fecha_ultimo_movimiento fechaMovimiento, coalesce(po.cuenta,0) cuentaObservacion " +
				"      FROM anuencias a " + 
				"     inner join tipo_anuencia ta on ta.cve_tipo_anuencia = a.cve_tipo_anuencia " + 
				"     inner join estatus_anuencia ea on ea.cve_estatus_anuencia = a.cve_estatus_anuencia " + 
				"     inner join cat_entidad ce on ce.cve_entidad = a.cve_entidad_solicitante " +
				"	   left join anuencia_complemento ac on ac.cve_anuencia = a.cve_anuencia " +		
				"      left join seguridad.usuario u on u.id = a.cve_usuario_solicitante " +
				"      left join (select count(0) cuenta, p3.idproceso from procesonodo p3, anuencias a3 where  p3.idnodo = 35 and  p3.idproceso = a3.id_proceso and  a3.cve_estatus_anuencia in (7,8) group by p3.idproceso) po on po.idproceso = a.id_proceso " + 
				"	  Where 1 = 1 "	;		
				
		
			  if (fechaInicio != "" && fechaFin != "") {
				  sql = sql + " AND a.fecha_solicitud_anuencia >= timestamp '" + fechaInicio + "'"; 
				  sql = sql + " AND a.fecha_solicitud_anuencia <= timestamp '" + fechaFin  + "'";
			  }
			  
			  if (numero != null) {
				  sql = sql + " AND a.cve_anuencia = " + numero;
				  
			  }
			  
			  if (folio != null && folio != "") {
				  sql = sql + " AND ac.num_oficio_respuesta_anuencia = '" + folio + "'";
			  }
			  
			  if (estatusConsulta != null && estatusConsulta.isPresent()){
				  sql = sql + " AND a.cve_estatus_anuencia = " + estatusConsulta.get().getId(); 
			  }
			  
			  if (tipoConsulta != null && tipoConsulta.isPresent()) {
				  sql = sql + " AND a.cve_tipo_anuencia = " + tipoConsulta.get().getId();
			  }
			  
			  if (entidadConsulta != null && entidadConsulta.isPresent()) {
				  sql = sql + " AND a.cve_entidad_solicitante = " + entidadConsulta.get().getId();
			  }
			  
			  if (usuarioConsulta != null && usuarioConsulta.isPresent()){
				  sql = sql + " AND a.cve_usuario_solicitante = " + usuarioConsulta.get().getId() ;
			  }
			  
			  if (catAreaAdministrativa != null && catAreaAdministrativa.isPresent()) {
				  sql = sql + " AND a.cve_area_admin_solicitamte = " + catAreaAdministrativa.get().getId() ;
			  }
			  
			  if (descripcion != null && descripcion != "") {
				  sql = sql + " AND upper(a.desc_anuencia) like upper('%" + descripcion + "%')";
			  }
			  
			  if (justificacion != null && justificacion != "") {
				  sql = sql + " AND upper(a.justificacion_anuencia) like upper('%" + justificacion + "%')";
			  }
			  
			  if (montoInicial != null && montoFinal != null) {
				  sql = sql + " AND a.monto_anuencia >= " + montoInicial ;
				  sql = sql + " AND a.monto_anuencia <= " + montoFinal ;
			  }
			  
			  if(isSolicitante) {
				  sql = sql + " AND a.cve_entidad_solicitante = " + idEntidad;
				  sql = sql + " AND a.cve_area_admin_solicitamte = " + idunidadAdministrativa;
			  }
			  if (fechaAutorizacionInicio != "" ) {				  
				  sql = sql + " AND ac.fecha_autorizacion_anuencia >= timestamp '" + fechaAutorizacionInicio + "'";			  
			  }			  
			  			  
			  if (fechaAutorizacionFin != "") {				   
				  sql = sql + " AND ac.fecha_autorizacion_anuencia <= timestamp '" + fechaAutorizacionFin  + "'";
			  }
		Query nativeQuery = em.createNativeQuery(sql, Tuple.class);
	
		List<Tuple> tuples = nativeQuery.getResultList();
		return tuples.stream()
            .map(t -> new BandejaAnuencia(t.get("id", Integer.class).longValue(), t.get("codigoTipoAnuencia", String.class), t.get("codigoEstatusAnuencia", String.class), 
            		t.get("numeroOficioRespuestaAnuencia", String.class),  t.get("fechaSolicitud", Date.class), t.get("formatoSalidaEntidad", String.class), t.get("formatoSalidaTipoAnuencia", String.class),
            		t.get("usuarioSolicitante", String.class), t.get("cantidadLotesAnuencia", Integer.class), t.get("montoTotalAnuencia", BigDecimal.class),            		
            		t.get("preValidacion", Short.class), t.get("justificacion", String.class), t.get("formatoSalidaEstatusAnuencia", String.class),t.get("fechaMovimiento", Date.class),
            		(BigInteger) t.get("cuentaObservacion")))
            .collect(Collectors.toList());		
	}
	
	@Override
	public List<AnuenciaDto> search(Date fechaInicio, Date fechaFin, Long numero, String folio, Long idEstatus,
			Long idTipo, Long idEntidad, Long idusuarioSolicitante, Long idunidadAdministrativa, String descripcion,
			String justificacion, BigDecimal montoInicial, BigDecimal montoFinal, Boolean isSolicitante) {
		// TODO Auto-generated method stub
		List<AnuenciaDto> listaResponse = new ArrayList<>();

		Optional<EstatusAnuencia> estatusConsulta = idEstatus != null ? estatusAnuenciaRepository.findById(idEstatus)
				: null;

		Optional<TipoAnuencia> tipoConsulta = idTipo != null ? tipoAnuenciaRepository.findById(idTipo) : null;

		Optional<CatalogoEntidades> entidadConsulta = idEntidad != null
				? catalogoEntidadesRepository.findById(idEntidad)
				: null;

		Optional<User> usuarioConsulta = idusuarioSolicitante != null ? userRepository.findById(idusuarioSolicitante)
				: null;

		Optional<CatalogoAreaAdministrativa> catAreaAdministrativa = idunidadAdministrativa != null
				? catAreaAdminRepository.findById(idunidadAdministrativa)
				: null;

		List<Anuencia> listaConsulta = anuenciaRepository.search(fechaInicio, fechaFin, numero, folio,
				estatusConsulta != null && estatusConsulta.isPresent() ? estatusConsulta.get() : null,
				tipoConsulta != null && tipoConsulta.isPresent() ? tipoConsulta.get() : null,
				entidadConsulta != null && entidadConsulta.isPresent() ? entidadConsulta.get() : null,
				usuarioConsulta != null && usuarioConsulta.isPresent() ? usuarioConsulta.get() : null,
				catAreaAdministrativa != null && catAreaAdministrativa.isPresent() ? catAreaAdministrativa.get() : null,
				descripcion, justificacion, montoInicial, montoFinal, isSolicitante);

		if (!listaConsulta.isEmpty()) {
			// this.recalculoTotales(listaConsulta);
			listaResponse.addAll(anuenciaMapperImpl.mapListAnuencia(listaConsulta));
		}

		return listaResponse;
	}

	@Override
	public List<EstatusAnuenciaDto> listEstatusAnuencia() {
		// TODO Auto-generated method stub
		List<EstatusAnuenciaDto> listaResponse = new ArrayList<>();
		List<EstatusAnuencia> listaConsulta = estatusAnuenciaRepository.findAll();

		if (!listaConsulta.isEmpty()) {
			listaResponse.addAll(anuenciaMapperImpl.mapListEstatusAnuencia(listaConsulta));
		}

		return listaResponse;
	}

	@Override
	@Transactional(readOnly = false)
	public AnuenciaDto cancelarAnuencia(Long id_anuencia) {

		Optional<Anuencia> anuencia = this.anuenciaRepository.findById(id_anuencia);

		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontró la anuencia -> " + id_anuencia);
		}

		if (anuencia.get().getEstatusAnuencia().getCodigo().equals(AUTORIZADA) && anuencia.get().getEstatusAnuencia().getCodigo().equals(FINALIZADA)
			 && anuencia.get().getEstatusAnuencia().getCodigo().equals(FINALIZADA_RECHAZADA)) {
			throw new RuntimeException("No se permite eliminar una anuencia con el estado: " + anuencia.get().getEstatusAnuencia().getCodigo() + "." );
		}

		Optional<EstatusAnuencia> estatus = estatusAnuenciaRepository.findByCodigo(CANCELADA);

		if (!estatus.isPresent()) {
			throw new RuntimeException("No se encontró la estatus con codigo -> " + CANCELADA);
		}

		anuencia.get().setEstatusAnuencia(estatus.get());

		Anuencia anuenciaUpdateEstatus = this.anuenciaRepository.save(anuencia.get());

		// this.recalculoTotal(anuenciaUpdateEstatus);

		return anuenciaMapperImpl.mapAnuencia(anuenciaUpdateEstatus);
	}

	/**
	 * Método que devuleve la lista de todas las areas administrativas
	 */
	@Override
	@Transactional
	public List<CatalogoAreaAdministrativaDto> listCatAreaAdminPorEntidad(Long idEntidad) {

		Optional<CatalogoEntidades> entidadConsulta = idEntidad != null
				? catalogoEntidadesRepository.findById(idEntidad)
				: null;

		List<CatalogoAreaAdministrativa> listCatAreaAdmin = catAreaAdminRepository
				.findByCatalogoEntidadesAndNivelAndActivo(entidadConsulta.get(), 4, true);

		return anuenciaMapperImpl.mapListCatAreaAdmin(listCatAreaAdmin);
	}

	@Override
	@Transactional
	public AnuenciaDto finalizarAnuencia(Long id_anuencia, AnuenciaDto anuenciaDto) throws UnknownHostException {
		// TODO Auto-generated method stub
		Optional<EstatusAnuencia> finalizada = estatusAnuenciaRepository.findByCodigo(FINALIZADA);
		Optional<EstatusAnuencia> finalizadaRechazada = estatusAnuenciaRepository.findByCodigo(FINALIZADA_RECHAZADA);

		if (anuenciaDto.getEstatusAnuenciaDto().getCodigo().equals(AUTORIZADA)) {
			anuenciaDto.getEstatusAnuenciaDto().setId(finalizada.get().getId());
		} else if (anuenciaDto.getEstatusAnuenciaDto().getCodigo().equals(RECHAZADA)) {
			anuenciaDto.getEstatusAnuenciaDto().setId(finalizadaRechazada.get().getId());
		}

		return this.actualizarAnuencia(id_anuencia, anuenciaDto);
	}

	
	@Override
	public List<BandejaAnuencia> listaFiltroAnuenciaUsuarioSql(String usuario) {
	User usuarioSolicitante = userRepository.findByUsuario(usuario);
		
		if (usuarioSolicitante == null) {
			throw new RuntimeException("No se obtuvo el objeto Usuario Solicitante: " + usuario);
		}		
				
		String sql=" SELECT a.cve_anuencia id, ta.codigo_tipo_anuencia codigoTipoAnuencia, ea.codigo_estatus_anuencia codigoEstatusAnuencia, " +
	            "	        ea.formatosalida_estatus_anuencia formatoSalidaEstatusAnuencia, a.fecha_solicitud_anuencia fechaSolicitud, a.cve_usuario_solicitante , " +
				"			a.pre_validacion preValidacion, a.justificacion_anuencia justificacion, " +
				"			a.numero_lote_anuencia cantidadLotesAnuencia, a.monto_anuencia montoTotalAnuencia," +
				"           ta.formatosalida_tipo_anuencia formatoSalidaTipoAnuencia, " +
				"           ce.formatosalida_entidad formatoSalidaEntidad, " +
				"           ac.num_oficio_respuesta_anuencia numeroOficioRespuestaAnuencia, " +
				"			u.usuario usuarioSolicitante, a.fecha_ultimo_movimiento fechaMovimiento, coalesce(po.cuenta,0) cuentaObservacion " +
				"      FROM anuencias a " + 
				"     inner join tipo_anuencia ta on ta.cve_tipo_anuencia = a.cve_tipo_anuencia " + 
				"     inner join estatus_anuencia ea on ea.cve_estatus_anuencia = a.cve_estatus_anuencia " + 
				"     inner join cat_entidad ce on ce.cve_entidad = a.cve_entidad_solicitante " +
				"	  left join anuencia_complemento ac on ac.cve_anuencia = a.cve_anuencia " +		
				"     left join seguridad.usuario u on u.id = a.cve_usuario_solicitante " +		
				"	  left join (select count(0) cuenta, p3.idproceso from procesonodo p3, anuencias a3 where  p3.idnodo = 35 and  p3.idproceso = a3.id_proceso and  a3.cve_estatus_anuencia in (7,8) group by p3.idproceso) po on po.idproceso = a.id_proceso "; 
		
			//buscar por usuario
			sql = sql + " WHERE u.usuario = '" + usuario + "'";
			
		Query nativeQuery = em.createNativeQuery(sql, Tuple.class);
	
		List<Tuple> tuples = nativeQuery.getResultList();
		return tuples.stream()
            .map(t -> new BandejaAnuencia(t.get("id", Integer.class).longValue(), t.get("codigoTipoAnuencia", String.class), t.get("codigoEstatusAnuencia", String.class), 
            		t.get("numeroOficioRespuestaAnuencia", String.class),  t.get("fechaSolicitud", Date.class), t.get("formatoSalidaEntidad", String.class), t.get("formatoSalidaTipoAnuencia", String.class),
            		t.get("usuarioSolicitante", String.class), t.get("cantidadLotesAnuencia", Integer.class), t.get("montoTotalAnuencia", BigDecimal.class),            		
            		t.get("preValidacion", Short.class), t.get("justificacion", String.class), t.get("formatoSalidaEstatusAnuencia", String.class),t.get("fechaMovimiento", Date.class),
            		(BigInteger) t.get("cuentaObservacion") ))
            .collect(Collectors.toList());
	}
	
	
	@Override
	public List<AnuenciaDto> listaFiltroAnuenciaUsuario(String usuario) {
		List<AnuenciaDto> listaAnuencia = new ArrayList<AnuenciaDto>();
		
		User usuarioSolicitante = userRepository.findByUsuario(usuario);

		if (usuarioSolicitante == null) {
			throw new RuntimeException("No se obtuvo el objeto Usuario Solicitante: " + usuarioSolicitante);
		}

		List<Anuencia> listaAnuenciaPorUsuario = this.anuenciaRepository.findByUsuarioSolicitante(usuarioSolicitante);

		if (!CollectionUtils.isEmpty(listaAnuenciaPorUsuario)) {
			listaAnuencia=  anuenciaMapperImpl.mapListAnuencia(listaAnuenciaPorUsuario);
		}
			
		return listaAnuencia;
	}

	@Override
	@Transactional
	public AnuenciaDto desValidarAnuencia(long id_anuencia, AnuenciaDto anuenciaDto) throws UnknownHostException {
		Optional<EstatusAnuencia> enValidacion = estatusAnuenciaRepository.findByCodigo(EN_VALIDACION);
		
		anuenciaDto.getEstatusAnuenciaDto().setId(enValidacion.get().getId());
		anuenciaDto.setFinalizada(false);
		return this.actualizarAnuencia(id_anuencia, anuenciaDto);
	}
	
	@Override
	@Transactional
	public AnuenciaDto firmaHashMasivo(long id_anuencia, FirmaHash firmasHash, String tipoFirma) throws UnknownHostException{
		
		Optional<Anuencia> anuencia = this.anuenciaRepository.findById(id_anuencia);

		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontr� la anuencia -> " + id_anuencia);
		}
							
		if (firmasHash.getHash() != null) {
			//System.out.println("solo tiene un hash a2:");	
			if ( firmasHash.getHash().equals(anuencia.get().getHashCadenaOriginal()) && tipoFirma.equalsIgnoreCase("DICTAMEN")) {	
				//System.out.println("firma dictamen 1");
				anuencia.get().setNumeroCertificado(firmasHash.getCertificado().getNumSerial());
				anuencia.get().setSelloDigital(firmasHash.getSelloDigital());
				anuencia.get().setUuidSelloDigital(firmasHash.getUuidSello());
				//System.out.println("uuidSello:"+firmasHash.getUuidSello());
			}
			if (firmasHash.getHash().equals(anuencia.get().getHashCadenaOriginalOficio()) && tipoFirma.equalsIgnoreCase("OFICIO")) {
				//System.out.println("firma oficio 1");
				anuencia.get().setNumeroCertificadoOficio(firmasHash.getCertificado().getNumSerial());
				anuencia.get().setSelloDigitalOficio(firmasHash.getSelloDigital());
				anuencia.get().setUuidSelloDigitalOficio(firmasHash.getUuidSello());
				//System.out.println("uuidSello:"+firmasHash.getUuidSello());
			}
		}
		else {
				//System.out.println(" tiene mas de un hash a3:"+firmasHash.getFirmas().size());
				List<Firmas>listaFirmas = firmasHash.getFirmas();
				listaFirmas.forEach(firma -> {			
					// valida los hash de la anuencia
					if (firma.getHash().equals(anuencia.get().getHashCadenaOriginal()) && tipoFirma.equalsIgnoreCase("DICTAMEN")) {
						//System.out.println("firma dictamen 2");
						anuencia.get().setNumeroCertificado(firmasHash.getCertificado().getNumSerial());
						anuencia.get().setSelloDigital(firma.getSelloDigital());
						anuencia.get().setUuidSelloDigital(firma.getUuidSello());
					}
					if (firma.getHash().equals(anuencia.get().getHashCadenaOriginalOficio()) && tipoFirma.equalsIgnoreCase("OFICIO")) {
						//System.out.println("firma oficio 2");
						anuencia.get().setNumeroCertificadoOficio(firmasHash.getCertificado().getNumSerial());
						anuencia.get().setSelloDigitalOficio(firma.getSelloDigital());
						anuencia.get().setUuidSelloDigitalOficio(firma.getUuidSello());
					}
								
					
					//valida los hash de documentos
					List<AnuenciaDocumento> listaDocumentos = anuenciaDocumentoRepository.findByAnuenciaAndBorrado(anuencia.get(), Boolean.FALSE);
					listaDocumentos.forEach(docto ->{
						if (firma.getHash().equals(docto.getHashDocumento()) && tipoFirma.equalsIgnoreCase("DICTAMEN")) {
							docto.setNumeroCertificado(firmasHash.getCertificado().getNumSerial());
							//docto.setSelloDigital(firma.getSelloDigital());
							anuenciaDocumentoRepository.save(docto);
						}
						
						if (firma.getHash().equals(docto.getHashDocumento()) && tipoFirma.equalsIgnoreCase("OFICIO")) {
							docto.setNumeroCertificadoOficio(firmasHash.getCertificado().getNumSerial());
							//docto.setSelloDigitalOficio(firma.getSelloDigital());
							anuenciaDocumentoRepository.save(docto);
						}				
						
					});
					
					
					//valida los hash de los documentos lotes
					List<SubCategoriaDocumento> listaDocumentosLotes = subCategoriaDocumentoRepository.findByAnuenciaAndBorrado(anuencia.get());
					listaDocumentosLotes.forEach(docLote ->{				
						if (firma.getHash().equals(docLote.getHashDocumento()) && tipoFirma.equalsIgnoreCase("DICTAMEN")) {
							docLote.setNumeroCertificado(firmasHash.getCertificado().getNumSerial());
							//docLote.setSelloDigital(firma.getSelloDigital());
							subCategoriaDocumentoRepository.save(docLote);
						}
						
						if (firma.getHash().equals(docLote.getHashDocumento()) && tipoFirma.equalsIgnoreCase("OFICIO")) {
							docLote.setNumeroCertificadoOficio(firmasHash.getCertificado().getNumSerial());
							//docLote.setSelloDigitalOficio(firma.getSelloDigital());
							subCategoriaDocumentoRepository.save(docLote);
						}						 
					 
					});
							
					
				});
		}
		Anuencia anuenciaUpdateEstatus = this.anuenciaRepository.save(anuencia.get());		
		return anuenciaMapperImpl.mapAnuencia(anuenciaUpdateEstatus);		
		
	}
	
	
	@Override
	public AnuenciaDto consultarAnuencia(Long numeroAnuencia, String numeroRequisicion) {
		
		Optional<EstatusAnuencia> estatusConsulta =  estatusAnuenciaRepository.findByCodigo("FINALIZADA");

		Optional <Anuencia>  anuenciaConsulta = anuenciaRepository.consultarAnuencia(estatusConsulta.get(), numeroAnuencia, numeroRequisicion);

		if (!anuenciaConsulta.isPresent()) {
			return new AnuenciaDto();
		}else {
			return anuenciaMapperImpl.mapAnuencia(anuenciaConsulta.get());
		}
	}

	
	public static KeyPair generateKeyPair() throws Exception {
	    KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
	    generator.initialize(2048, new SecureRandom());
	    KeyPair pair = generator.generateKeyPair();

	    return pair;
	}
	
	public static String encrypt(byte[] content, PublicKey publicKey) throws Exception {
	    Cipher encryptCipher = Cipher.getInstance("RSA");
	    encryptCipher.init(Cipher.ENCRYPT_MODE, publicKey);

	    byte[] cipherText = encryptCipher.doFinal(content);

	    return java.util.Base64.getEncoder().encodeToString(cipherText);
	}
	
	public static String decrypt(String cipherText, PrivateKey privateKey) throws Exception {
	    byte[] bytes = java.util.Base64.getDecoder().decode(cipherText);

	    Cipher decriptCipher = Cipher.getInstance("RSA");
	    decriptCipher.init(Cipher.DECRYPT_MODE, privateKey);

	    return new String(decriptCipher.doFinal(bytes));
	}
	
	public static PublicKey getPublicKey(String key){
	    try{
	        byte[] byteKey = java.util.Base64.getDecoder().decode(key.getBytes());
	        X509EncodedKeySpec X509publicKey = new X509EncodedKeySpec(byteKey);
	        KeyFactory kf = KeyFactory.getInstance("RSA");

	        return kf.generatePublic(X509publicKey);
	    }
	    catch(Exception e){
	        e.printStackTrace();
	    }

	    return null;
	}
	
	public static PrivateKey getPrivateKey(String key){
	    try{
	        byte[] byteKey = java.util.Base64.getDecoder().decode(key.getBytes());
	        
	        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(byteKey);
	        KeyFactory kf = KeyFactory.getInstance("RSA");
	        
	        return kf.generatePrivate(keySpec);
	    }
	    catch(Exception e){
	        e.printStackTrace();
	    }

	    return null;
	}

}
