package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia.DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia.VISTOBUENO;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaConCopia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaLoteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PeriodoAdministracionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaCopiaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaDictamenVistoBuenoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRespuestaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaSolicitudRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UserRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UsuarioConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.service.ReporteComplementoService;

@Service("reporteComplementoServiceImpl")
@Transactional(readOnly = true)
public class ReporteComplementoServiceImpl implements ReporteComplementoService {
	@Autowired
	AnuenciaRepository anuenciaRepository;

	@Autowired
	PeriodoAdministracionRepository periodoAdministracionRepository;

	@Autowired
	PlantillaCopiaOficioRepository plantillaCopiaOficioRepository;

	@Autowired
	PlantillaOficioRepository plantillaOficioRepository;

	@Autowired
	PlantillaDictamenVistoBuenoRepository plantillaDictamenVistoBuenoRepository;

	@Autowired
	PlantillaSolicitudRepository plantillaSolicitudRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	UsuarioConCopiaRepository usuarioConCopiaRepository;
	
	@Autowired
	AnuenciaConCopiaRepository anuenciaConCopiaRepository;
	
	@Autowired
	PlantillaOficioRespuestaConCopiaRepository plantillaRepository;
	
    @Autowired
	AnuenciaLoteRepository anuenciaLoteRepository;
	/**
	 * Metodo que actualizara anuencia complemento con el fin de actualizar los datos suficientes para la impresion de loa 4 tipos reportes 
	 */
	@Override
	@Transactional
	public void poblarDatosReportes(Long idAnuencia,String estatusAnuencia) {
		System.out.println("Ingresa a Poblar datos");
		
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);
		if (!anuencia.isPresent())
			throw new RuntimeException("No se encontrï¿½ la anuencia  => " + idAnuencia);
					
			if(anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN)) {
			
				Optional<PlantillaOficio> plantillaOficionDictamen = plantillaOficioRepository.
						findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(anuencia.get().getFechaOficioRespuestaAnuencia()!=null?anuencia.get().getFechaOficioRespuestaAnuencia():new Date(), DICTAMEN, Boolean.TRUE);				
				//Optional<PlantillaDictamenVistoBueno> plantillaDictamen = plantillaDictamenVistoBuenoRepository.findByTipo(DICTAMEN);
				Optional<PlantillaDictamenVistoBueno> plantillaDictamen = plantillaDictamenVistoBuenoRepository.findTopByFechaInicioVigenciaLessThanEqualAndTipo(anuencia.get().getFechaOficioRespuestaAnuencia()!=null?anuencia.get().getFechaOficioRespuestaAnuencia():new Date(), DICTAMEN);
																
				String cadenaConCopia = this.convertStringConCopia(plantillaOficionDictamen.get(),anuencia.get().getUsuarioSolicitante().getUsuario());
				anuencia.get().setAnuenciaOficioRespuestaConCopia(cadenaConCopia);
				
				//--------REPORTE OFICIO-------------------------------------------------------------------------------------------------------------------------------
				// HEADER ENCABEZADO OFICIO DICTAMEN-
				anuencia.get().setLogoOficioDictamen(plantillaOficionDictamen.get().getUsuarioEncabezado().getCatalogoEntidades().getLogotipo().getDescripcion());
				anuencia.get().setUsuarioEncabezadoOficioDictamen(plantillaOficionDictamen.get().getUsuarioEncabezado().getTituloAbreviado() + 
						plantillaOficionDictamen.get().getUsuarioEncabezado().getNombreCompleto());
				anuencia.get().setPuestoUsuarioOficioDictamen(plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());
				
				
				String direccionOficionDictamen = (plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle()!= null?plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle():"") +" "+
				(plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia()!=null ? plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia():"") +
						 (plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() != null ? " C.P." + plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal():"") + " "+ 
				plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " 
						+  (plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null ?plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():"");
						 
				// FOOTER OFICION DICTAMEN		
				anuencia.get().setDireccionOficioDictamen(direccionOficionDictamen);
				anuencia.get().setTelefonoOficioDictamen(plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
				anuencia.get().setNumeroExtOficioDictamen(plantillaOficionDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				anuencia.get().setLeyendaOficio(plantillaOficionDictamen.get().getLeyenda());
				
				String strOficioPlantilla = getOficioPlantillaAdquisicionContratacion(anuencia.get());
				anuencia.get().setContenidoPlantillaOficioDictamen(strOficioPlantilla);

				if(anuencia.get().getNumeroOficioSolicitud() != null) {
					anuencia.get().setContenidoPlantillaOficioDictamen(anuencia.get().getContenidoPlantillaOficioDictamen().replace("$F{NUMEROOFICIOSOLICITUD}", anuencia.get().getNumeroOficioSolicitud()));
				}

				if(anuencia.get().getId() != null) {
					anuencia.get().setContenidoPlantillaOficioDictamen(anuencia.get().getContenidoPlantillaOficioDictamen().replace("$F{NUMEROANUENCIA}", anuencia.get().getId().toString()));					
				}				
				
				anuencia.get().setUsuarioNombreCompletoDictamenVb(anuencia.get().getUsuarioSolicitante().getNombreCompleto());	
				anuencia.get().setUsuarioEncabezadoPuestoOficioDictamenVb(anuencia.get().getUsuarioSolicitante().getAreaAdministrativa().getPuesto());							

				//--------REPORTE DICTAMEN---------------------------------------------------------------------------------------------------------------------------------
				String direccionDictamen = (plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() != null ?plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle():"") +" "+
				(plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() != null ? plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia():"") +
						(plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() != null ? " C.P." + plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal():"") + " "+  
				(plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad()!= null ?plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad():"" )+ " " 
						+  (plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null ? plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():"");
						 
				// HEADER REPORTE DICTAMEN
				anuencia.get().setLogoDictamen(plantillaDictamen.get().getUsuarioEncabezado().getCatalogoEntidades().getLogotipo().getDescripcion());
				anuencia.get().setUsuarioEncabezadoDictamen(plantillaDictamen.get().getUsuarioEncabezado().getTituloAbreviado() + plantillaDictamen.get().getUsuarioEncabezado().getNombreCompleto());
				anuencia.get().setPuestoUsuarioDictamen(plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());
				
				// HEADER FOOTER DICTAMEN
				anuencia.get().setDireccionDictamen(direccionDictamen);
				anuencia.get().setTelefonoDictamen(plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
				anuencia.get().setNumeroExtDictamen(plantillaDictamen.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
			
				anuencia.get().setFundamentoLegalDictamen(plantillaDictamen.get().getFundamentoLegal());


				if(anuencia.get().getNumeroOficioSolicitud() != null) {
					anuencia.get().setFundamentoLegalDictamen(anuencia.get().getFundamentoLegalDictamen().replace("$F{NUMEROOFICIOSOLICITUD}", anuencia.get().getNumeroOficioSolicitud()));
				}

				if(anuencia.get().getFechaOficioSolicitud() != null) {
					String fechaOficioSolicitud = new SimpleDateFormat("dd 'de' MMMM 'del' yyyy").format(anuencia.get().getFechaOficioSolicitud());
					
					anuencia.get().setFundamentoLegalDictamen(anuencia.get().getFundamentoLegalDictamen().replace("$F{FECHAOFICIOSOLICITUD}", fechaOficioSolicitud));
				}
				

				//anuencia.get().setDictamenPlantillaDictamen(plantillaDictamen.get().getDictamen());
				if (anuencia.get().getDictamenPlantillaDictamen() == null) {
					anuencia.get().setDictamenPlantillaDictamen(plantillaDictamen.get().getDictamen());
				} else {
					String strDictamenPlantilla = getDictamenPlantillaCompraContratacion(anuencia.get(), plantillaDictamen.get());
					anuencia.get().setDictamenPlantillaDictamen(strDictamenPlantilla);
				}

				anuencia.get().setPiePlantillaDictamen(plantillaDictamen.get().getPiePlantilla());
				anuencia.get().setNotaPlantillaDictamen(plantillaDictamen.get().getNotaPlantilla());
				anuencia.get().setLeyendaDictamen(plantillaDictamen.get().getLeyenda());
				
				// actualizacion del complemento de la anuencia
				anuenciaRepository.save(anuencia.get());
				
			} else if(anuencia.get().getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {
				Optional<PlantillaOficio> plantillaOficionVb = plantillaOficioRepository.findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(anuencia.get().getFechaOficioRespuestaAnuencia()!=null?anuencia.get().getFechaOficioRespuestaAnuencia():new Date(), VISTOBUENO, Boolean.TRUE);
				
				//Optional<PlantillaDictamenVistoBueno> plantillaVistoBueno = plantillaDictamenVistoBuenoRepository.findByTipo(VISTOBUENO);
				Optional<PlantillaDictamenVistoBueno> plantillaVistoBueno = plantillaDictamenVistoBuenoRepository.findTopByFechaInicioVigenciaLessThanEqualAndTipo(anuencia.get().getFechaOficioRespuestaAnuencia()!=null?anuencia.get().getFechaOficioRespuestaAnuencia():new Date(), VISTOBUENO);
				String cadenaConCopia = this.convertStringConCopia(plantillaOficionVb.get(), anuencia.get().getUsuarioSolicitante().getUsuario());
				anuencia.get().setAnuenciaOficioRespuestaConCopia(cadenaConCopia);
				
				// -----------------------------REPORTE OFICIO VB-------------------------------------------------------------------------------------------------------------------
				//ENCABEZADO DEL REPORTE OFICIO VB
				anuencia.get().setLogoOficioVb(plantillaOficionVb.get().getUsuarioEncabezado().getCatalogoEntidades().getLogotipo().getDescripcion());
				anuencia.get().setUsuarioEncabezadoOficioVistoBueno(plantillaOficionVb.get().getUsuarioEncabezado().getTituloAbreviado() + 
						plantillaOficionVb.get().getUsuarioEncabezado().getNombreCompleto());
				anuencia.get().setPuestoUsuarioOficioVistoBueno(plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());
				 
				
				String direccionOficionVb = (plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() != null ? plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle():"") +" "+ 
				(plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() != null ? plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() :"" )+
						(plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() != null ? " C.P."+ plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal():"") + " "+  
				(plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() != null ?plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad():"") + " " 
						+  (plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null ?plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():"");
						 
				//FOOOTER DEL REPORTE OFICIO VB
				anuencia.get().setDireccionOficioVistoBueno(direccionOficionVb);
				anuencia.get().setTelefonoOficioVistoBueno(plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
				anuencia.get().setNumeroExtOficioVistoBueno(plantillaOficionVb.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				anuencia.get().setLeyendaOficio(plantillaOficionVb.get().getLeyenda());
				
				String strOficioPlantilla = getOficioPlantillaAdquisicionContratacion(anuencia.get());
				anuencia.get().setContenidoPlantillaOficioVistoBueno(strOficioPlantilla);

				if(anuencia.get().getNumeroOficioSolicitud() != null) {
					anuencia.get().setContenidoPlantillaOficioVistoBueno(anuencia.get().getContenidoPlantillaOficioVistoBueno().replace("$F{NUMEROOFICIOSOLICITUD}", anuencia.get().getNumeroOficioSolicitud()));
				}

				if(anuencia.get().getId() != null) {
					anuencia.get().setContenidoPlantillaOficioVistoBueno(anuencia.get().getContenidoPlantillaOficioVistoBueno().replace("$F{NUMEROANUENCIA}", anuencia.get().getId().toString()));
				}		
								
				anuencia.get().setUsuarioNombreCompletoDictamenVb(anuencia.get().getUsuarioSolicitante().getNombreCompleto());	
				anuencia.get().setUsuarioEncabezadoPuestoOficioDictamenVb(anuencia.get().getUsuarioSolicitante().getAreaAdministrativa().getPuesto());
				anuencia.get().setEntidadFormatoSalidaOficioDictamenVb(anuencia.get().getCatalogoEntidade().getFormatoSalida());
				// -----------------------------REPORTE VISTO BUENO-------------------------------------------------------------------------------------------------------------------

				String direccionVistoBueno = (plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() != null ? plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() : "") +" "+
						(plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() != null ?plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia():"")+
						(plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() != null ? " C.P." + plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal():"")  + " "+  
						(plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() != null ?plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad():"") + " "
						+  (plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null ? plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():"");
						 
				//ENCABEZADO DEL REPORTE VB
				anuencia.get().setLogoVistoBueno(plantillaVistoBueno.get().getUsuarioEncabezado().getCatalogoEntidades().getLogotipo().getDescripcion());
				anuencia.get().setUsuarioEncabezadoVistoBueno(plantillaVistoBueno.get().getUsuarioEncabezado().getTituloAbreviado() + plantillaVistoBueno.get().getUsuarioEncabezado().getNombreCompleto());
				anuencia.get().setPuestoUsuarioVistoBueno(plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());	

				anuencia.get().setDireccionVistoBueno(direccionVistoBueno);
				anuencia.get().setTelefonoVistoBueno(plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
				anuencia.get().setNumeroExtVistoBueno(plantillaVistoBueno.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				
				anuencia.get().setFundamentoLegalVistoBueno(plantillaVistoBueno.get().getFundamentoLegal());

				if(anuencia.get().getNumeroOficioSolicitud() != null) {
					anuencia.get().setFundamentoLegalVistoBueno(anuencia.get().getFundamentoLegalVistoBueno().replace("$F{NUMEROOFICIOSOLICITUD}", anuencia.get().getNumeroOficioSolicitud()));
				}

				if(anuencia.get().getFechaOficioSolicitud() != null) {
					String fechaOficioSolicitud = new SimpleDateFormat("dd 'de' MMMM 'del' yyyy").format(anuencia.get().getFechaOficioSolicitud());
					
					anuencia.get().setFundamentoLegalVistoBueno(anuencia.get().getFundamentoLegalVistoBueno().replace("$F{FECHAOFICIOSOLICITUD}", fechaOficioSolicitud));
					
				}

				//anuencia.get().setDictamenPlantillaVistoBueno(plantillaVistoBueno.get().getDictamen());
				if (anuencia.get().getDictamenPlantillaVistoBueno() == null) {
					anuencia.get().setDictamenPlantillaVistoBueno(plantillaVistoBueno.get().getDictamen());
				} else {
					String strDictamenPlantilla = getDictamenPlantillaCompraContratacion(anuencia.get(), plantillaVistoBueno.get());
					anuencia.get().setDictamenPlantillaVistoBueno(strDictamenPlantilla);
				}

				anuencia.get().setPiePlantillaVistoBueno(plantillaVistoBueno.get().getPiePlantilla());
				anuencia.get().setNotaPlantillaVistoBueno(plantillaVistoBueno.get().getNotaPlantilla());
				anuencia.get().setLeyendaDictamen(plantillaVistoBueno.get().getLeyenda());
								
				//NUEVOS CAMPOS
				anuencia.get().setUsuarioNombreCompletoDictamenVb(anuencia.get().getUsuarioSolicitante().getNombreCompleto());
				anuencia.get().setUsuarioPuestoDictamenVb(anuencia.get().getUsuarioSolicitante().getAreaAdministrativa().getPuesto());
				anuencia.get().setEntidadFormatoSalidaDictamenVb(anuencia.get().getCatalogoEntidade().getFormatoSalida());

				anuenciaRepository.save(anuencia.get());
			}			
	
			if(anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN)) {
				Optional<PlantillaSolicitud> plantillaSolicitudDictamen = plantillaSolicitudRepository.findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(anuencia.get().getFechaOficioSolicitud()!=null?anuencia.get().getFechaOficioSolicitud():new Date(), PlantillaSolicitud.SOLICITUD_DICTAMEN, Boolean.TRUE);
				
				String direccionOficioSolicitud = (anuencia.get().getCatalogoAreaAdministrativa().getCalle() !=null ? anuencia.get().getCatalogoAreaAdministrativa().getCalle():"") +" "+ 
				(anuencia.get().getCatalogoAreaAdministrativa().getColonia() != null ? anuencia.get().getCatalogoAreaAdministrativa().getColonia():"" )+
						(anuencia.get().getCatalogoAreaAdministrativa().getCodigoPostal() != null ?  " C.P."+ anuencia.get().getCatalogoAreaAdministrativa().getCodigoPostal():" ") + " "+  
				(anuencia.get().getCatalogoAreaAdministrativa().getLocalidad() != null?anuencia.get().getCatalogoAreaAdministrativa().getLocalidad():"") + " " 
						+ (anuencia.get().getCatalogoAreaAdministrativa().getMunicipio() != null? anuencia.get().getCatalogoAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():"");
					
				
				anuencia.get().setDireccionOficioSolicitud(direccionOficioSolicitud);
				anuencia.get().setTelefonoOficioSolicitud(anuencia.get().getCatalogoAreaAdministrativa().getTelefonoOficina());
				anuencia.get().setNombreDestinatarioSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatario().getTituloAbreviado() + " " + plantillaSolicitudDictamen.get().getUsuarioDestinatario().getNombreCompleto());
				anuencia.get().setPuestoDestinatarioSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatario().getAreaAdministrativa().getPuesto());
				anuencia.get().setNombreDestinatarioAtencionSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatarioAtencion().getTituloAbreviado() + " " +  plantillaSolicitudDictamen.get().getUsuarioDestinatarioAtencion().getNombreCompleto());
				anuencia.get().setPuestoDestinatarioAtencionSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatarioAtencion().getAreaAdministrativa().getPuesto());
				
				String strSolicitudPlantilla = getCuerpoPlantillaSolicitudAquisicionContratacion(anuencia.get(), plantillaSolicitudDictamen.get());				
				anuencia.get().setCuerpoPlantillaSolicitudDictamen(strSolicitudPlantilla);
				//anuencia.get().setCuerpoPlantillaSolicitudDictamen(plantillaSolicitudDictamen.get().getCuerpoPlantilla());
				anuencia.get().setNotaPlantillaSolicitudDictamen(plantillaSolicitudDictamen.get().getNota());				
				anuencia.get().setLeyendaSolicitud(plantillaSolicitudDictamen.get().getLeyenda());
				
				anuencia.get().setUsuarioEncabezadoSolicitud(anuencia.get().getUsuarioSolicitante().getNombreCompleto());	
				anuencia.get().setUsuarioEncabezadoPuestoSolicitud(anuencia.get().getUsuarioSolicitante().getAreaAdministrativa().getPuesto());
				anuencia.get().setLogoSolicitud(anuencia.get().getCatalogoEntidade().getLogotipo().getDescripcion());
				
				String conCopia = this.convertStringSolicitudConCopia(anuencia.get().getUsuarioSolicitante().getUsuario(),plantillaSolicitudDictamen.get());
				anuencia.get().setAnuenciaConCopiaSolicitud(conCopia);
				
				anuenciaRepository.save(anuencia.get());
				
			} else if(anuencia.get().getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {
				Optional<PlantillaSolicitud> plantillaSolicitudVoBo = plantillaSolicitudRepository.findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(anuencia.get().getFechaOficioSolicitud()!=null?anuencia.get().getFechaOficioSolicitud():new Date(), PlantillaSolicitud.SOLICITUD_VISTOBUENO, Boolean.TRUE);
				
				String direccionOficioSolicitud = (anuencia.get().getCatalogoAreaAdministrativa().getCalle() != null ? anuencia.get().getCatalogoAreaAdministrativa().getCalle(): "") +" "+ 
				(anuencia.get().getCatalogoAreaAdministrativa().getColonia() != null ? anuencia.get().getCatalogoAreaAdministrativa().getColonia():"" )+
						(anuencia.get().getCatalogoAreaAdministrativa().getCodigoPostal() != null ? anuencia.get().getCatalogoAreaAdministrativa().getCodigoPostal(): "") + " "+ (anuencia.get().getCatalogoAreaAdministrativa().getLocalidad() != null ?anuencia.get().getCatalogoAreaAdministrativa().getLocalidad(): "") + " " + 
				(anuencia.get().getCatalogoAreaAdministrativa().getMunicipio() != null ? " C.P." +anuencia.get().getCatalogoAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():"");
				
				anuencia.get().setDireccionOficioSolicitud(direccionOficioSolicitud);
				anuencia.get().setTelefonoOficioSolicitud(anuencia.get().getCatalogoAreaAdministrativa().getTelefonoOficina());
				anuencia.get().setNombreDestinatarioSolicitud(plantillaSolicitudVoBo.get().getUsuarioDestinatario().getTituloAbreviado() + " " + plantillaSolicitudVoBo.get().getUsuarioDestinatario().getNombreCompleto());
				anuencia.get().setPuestoDestinatarioSolicitud(plantillaSolicitudVoBo.get().getUsuarioDestinatario().getAreaAdministrativa().getPuesto());
				anuencia.get().setNombreDestinatarioAtencionSolicitud(plantillaSolicitudVoBo.get().getUsuarioDestinatarioAtencion().getTituloAbreviado() + " " + plantillaSolicitudVoBo.get().getUsuarioDestinatarioAtencion().getNombreCompleto());
				anuencia.get().setPuestoDestinatarioAtencionSolicitud(plantillaSolicitudVoBo.get().getUsuarioDestinatarioAtencion().getAreaAdministrativa().getPuesto());
				
				anuencia.get().setCuerpoPlantillaSolicitudVb(plantillaSolicitudVoBo.get().getCuerpoPlantilla());
				anuencia.get().setNotaPlantillaSolicitudVb(plantillaSolicitudVoBo.get().getNota());							

				anuencia.get().setUsuarioEncabezadoSolicitud(anuencia.get().getUsuarioSolicitante().getNombreCompleto());	
				anuencia.get().setUsuarioEncabezadoPuestoSolicitud(anuencia.get().getUsuarioSolicitante().getAreaAdministrativa().getPuesto());
				anuencia.get().setLogoSolicitud(anuencia.get().getCatalogoEntidade().getLogotipo().getDescripcion());
				anuencia.get().setLeyendaSolicitud(plantillaSolicitudVoBo.get().getLeyenda());
				
				String conCopia = this.convertStringSolicitudConCopia(anuencia.get().getUsuarioSolicitante().getUsuario(),plantillaSolicitudVoBo.get());
				anuencia.get().setAnuenciaConCopiaSolicitud(conCopia);
				anuenciaRepository.save(anuencia.get());
			}
		
	}
	
	@Override
	public String getDictamenPlantillaCompraContratacion(Anuencia anuencia, PlantillaDictamenVistoBueno plantillaDictamenVistoBueno) {
		String strDictamenPlantilla = plantillaDictamenVistoBueno.getDictamen();
		String strCadena = "compra";
		String strCadena2 = "adquisición";
		List<AnuenciaLote> lotes = anuenciaLoteRepository.findByAnuencia(anuencia);
		
		boolean hayLote = false;
		if (!lotes.isEmpty()) {
			hayLote = true;
			String strCodigo = lotes.get(0).getPartida().getCodigo();
			if (!strCodigo.isEmpty())
				if (String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("2") || String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("3")){
					strCadena = "contratación";
					strCadena2 = "contratación";
				}
		}
//		-------------------------------------------------------------------------------------------
//		V1: EDITA EL VALOR DEL DICTAMEN DE LA ANUENCIA
//		String strTipo = anuencia.getTipoAnuencia().getCodigo();
//		if (strTipo.equals(DICTAMEN)) {
//			if (anuencia.getDictamenPlantillaDictamen() != null) {
//				strDictamenPlantilla = anuencia.getDictamenPlantillaDictamen().replace("$F{COMPRACONTRATACION}", strCadena);
//			}
//		} else if (strTipo.equals(VISTOBUENO)) {
//			if (anuencia.getDictamenPlantillaVistoBueno() != null) {
//				strDictamenPlantilla = anuencia.getDictamenPlantillaVistoBueno().replace("$F{COMPRACONTRATACION}", strCadena);
//			}
//		}
//		
//		return strDictamenPlantilla;
//		V2: EDITA EL VALOR DEL DICTAMEN DE LA PLANTILLA
		return hayLote
			? strDictamenPlantilla.replace("$F{COMPRACONTRATACION}", strCadena).replace("$F{ADQUISICIONCONTRATACION}", strCadena2) 
			: strDictamenPlantilla;
//		-------------------------------------------------------------------------------------------
	}
	
	@Override
	public String getCuerpoPlantillaSolicitudAquisicionContratacion(Anuencia anuencia, PlantillaSolicitud plantillaSolicitud){
		  String strSolicitudPlantilla = plantillaSolicitud.getCuerpoPlantilla();
		  String strCadena = "adquisición";
		  List<AnuenciaLote> lotes = anuenciaLoteRepository.findByAnuencia(anuencia);			  
		  boolean hayLote = false;
		  if (!lotes.isEmpty()) {			  
			  hayLote = true;
			  String strCodigo = lotes.get(0).getPartida().getCodigo();			  
			  if (!strCodigo.isEmpty())
			      if (String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("2") || String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("3")) {
						strCadena = "contratación";				
				  }
		  }
	      return hayLote ? strSolicitudPlantilla.replace("$F{ADQUISICIONCONTRATACION}", strCadena) : strSolicitudPlantilla;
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
				if (String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("2") || String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("3")) {						
					strCadenaOficio = "contratación";
				}
		}
		
		if (strTipo.equals(DICTAMEN)) {				
			if (anuencia.getContenidoPlantillaOficioDictamen() != null) {
				Optional<PlantillaOficio> plantillaOficio = plantillaOficioRepository.//findByTipo(DICTAMEN);
						findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(anuencia.getFechaOficioRespuestaAnuencia()!=null?anuencia.getFechaOficioRespuestaAnuencia():new Date(), DICTAMEN, Boolean.TRUE);
				strOficioPlantilla = hayLote
					? plantillaOficio.get().getContenidoPlantilla().replace("$F{ADQUISICIONCONTRATACION}",strCadenaOficio)
					: plantillaOficio.get().getContenidoPlantilla();
			}
		} else if (strTipo.equals(VISTOBUENO)) {				
			if (anuencia.getContenidoPlantillaOficioVistoBueno() != null) {
				Optional<PlantillaOficio> plantillaOficioVistoBueno = plantillaOficioRepository.//findByTipo(VISTOBUENO);
						findTopByFechaInicioVigenciaLessThanEqualAndTipoAndActivoOrderByFechaInicioVigenciaDesc(anuencia.getFechaOficioRespuestaAnuencia()!=null?anuencia.getFechaOficioRespuestaAnuencia():new Date(), VISTOBUENO, Boolean.TRUE);
				strOficioPlantilla = hayLote 
					? plantillaOficioVistoBueno.get().getContenidoPlantilla().replace("$F{ADQUISICIONCONTRATACION}", strCadenaOficio)
					: plantillaOficioVistoBueno.get().getContenidoPlantilla();
			}
		}
		
		return strOficioPlantilla;
	}

	@Override
	@Transactional
	public void grabarConCopia(long idAnuencia, String usuario) {
		// TODO Auto-generated method stub
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);
		User user = userRepository.findByUsuario(usuario);
		int total = 0;
		

		List<UsuarioConCopia> listaConsulta = usuarioConCopiaRepository.findByUsuario(user);
		
		if (!CollectionUtils.isEmpty(listaConsulta)) {
			total = listaConsulta.size();
			
			listaConsulta.forEach(ccp -> {
				
				AnuenciaConCopia anuenciaConCopia = new AnuenciaConCopia();
				
				BeanUtils.copyProperties(ccp, anuenciaConCopia);
				anuenciaConCopia.setAnuencia(anuencia.get());
				anuenciaConCopia.setId(null);
				
				anuenciaConCopiaRepository.save(anuenciaConCopia);
			});
			
		}

//		List<PlantillaOficioRespuestaConCopia> listaConCopiaDefault = this.plantillaRepository.findByPlantillaSolicitud(n);
//		
//		if (!CollectionUtils.isEmpty(listaConCopiaDefault)) {
//			
//			for(PlantillaOficioRespuestaConCopia ccp: listaConCopiaDefault) {
//				total = total +1;
//				
//				AnuenciaConCopia anuenciaConCopiaDefault = new AnuenciaConCopia();
//				
//				anuenciaConCopiaDefault.setCargo(ccp.getCargo());
//				anuenciaConCopiaDefault.setNombre(ccp.getNombreCompleto());
//				anuenciaConCopiaDefault.setTitulo(ccp.getTitulo());
//				anuenciaConCopiaDefault.setAnuencia(anuencia.get());
//				anuenciaConCopiaDefault.setOrden(total);
//				anuenciaConCopiaDefault.setId(null);
//				
//				anuenciaConCopiaRepository.save(anuenciaConCopiaDefault);
//			}
//		}

		
	}

	/**
	 * Union de los usuarios con copia una solicitud con el oficio de respuesta.
	 * @param plantillaOficio
	 * @param usuario
	 * @return
	 */
	@Transactional
	public String convertStringConCopia (PlantillaOficio plantillaOficio, String usuario) {
		String cadenaConCopia = "";
		User user = userRepository.findByUsuario(usuario);
		List<UsuarioConCopia> listaConsulta = usuarioConCopiaRepository.findByUsuario(user);
		
		List<PlantillaOficioRespuestaConCopia> plantillasConCopia = this.plantillaRepository
				.findByPlantillaOficioOrderByOrdenAsc(plantillaOficio);
	
		for (PlantillaOficioRespuestaConCopia data : plantillasConCopia) {
			cadenaConCopia += "||" +"#"+   data.getTitulo() +"#"+  data.getNombreCompleto() +"#"+  data.getCargo()+"#"+ "||";
		}

		if (!CollectionUtils.isEmpty(listaConsulta)) {
			
			for (UsuarioConCopia ccp : listaConsulta) {
				Boolean encontrar = plantillasConCopia.stream().anyMatch(conCopia -> conCopia.getNombreCompleto().trim().equals(ccp.getNombre().trim())); 
				
				if(!encontrar) {
					cadenaConCopia += "||" +"#"+   ccp.getTitulo() +"#"+  ccp.getNombre() +"#"+  ccp.getCargo()+"#"+ "||";
				}
			}	
		}
		
		return cadenaConCopia;	
	}
	
	/**
	 * Mecanismo para el grabado de la informacion de los usuarios con copia de una solicitud anexando los default.
	 * @param usuario
	 * @return
	 */
	@Transactional
	public String convertStringSolicitudConCopia (String usuario,PlantillaSolicitud plantillaSolicitud) {
		User user = userRepository.findByUsuario(usuario);
		
		String cadenaConCopia = "";

		List<UsuarioConCopia> listaConsulta = usuarioConCopiaRepository.findByUsuario(user);
		List<PlantillaOficioRespuestaConCopia> listaConCopiaDefault = this.plantillaRepository.findByPlantillaSolicitud(plantillaSolicitud);
		
		if (!CollectionUtils.isEmpty(listaConsulta)) {
			for (UsuarioConCopia ccp : listaConsulta) {
				cadenaConCopia += "||" +"#"+   ccp.getTitulo() +"#"+  ccp.getNombre() +"#"+  ccp.getCargo()+"#"+ "||";
			}	
		}

		if (!CollectionUtils.isEmpty(listaConCopiaDefault)) {
			
			for(PlantillaOficioRespuestaConCopia ccp: listaConCopiaDefault) {
				
				Boolean encontrar = listaConsulta.stream().anyMatch(conCopia -> conCopia.getNombre().trim().equals(ccp.getNombreCompleto().trim())); 
				
				if(!encontrar) {
					cadenaConCopia += "||" +"#"+   ccp.getTitulo() +"#"+  ccp.getNombreCompleto() +"#"+  ccp.getCargo()+"#"+ "||";
				}
				
			}
		}

		return cadenaConCopia;	
	}
}
