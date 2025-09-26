package mx.gob.tabasco.sa.anuencia.service.impl;

import static mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion.RECHAZADA;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia.DICTAMEN;
import static mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia.VISTOBUENO;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
//import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
//import java.util.StringTokenizer;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import mx.gob.tabasco.sa.anuencia.data.bean.LoteDocumentosAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaDocumentoRequerido;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoAreaAdministrativa;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoProyectos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoSubCategorias;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.model.Documento;
import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.EstatusObservacion;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficio;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaOficioRespuestaConCopia;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaSolicitud;
import mx.gob.tabasco.sa.anuencia.data.model.TipoAnuencia;
import mx.gob.tabasco.sa.anuencia.data.model.TipoDocumento;
import mx.gob.tabasco.sa.anuencia.data.model.User;
import mx.gob.tabasco.sa.anuencia.data.model.UsuarioConCopia;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaDocumentoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaLoteRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.AnuenciaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.EstatusObservacionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PeriodoAdministracionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaCopiaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaDictamenVistoBuenoRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaOficioRespuestaConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.PlantillaSolicitudRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.UsuarioConCopiaRepository;
import mx.gob.tabasco.sa.anuencia.service.ReporteService;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

@Service("reporteServiceImpl")
@Transactional(readOnly = true)
public class ReporteServiceImpl implements ReporteService {

	@Autowired
	AnuenciaRepository anuenciaRepository;

	@Autowired
	PeriodoAdministracionRepository periodoAdministracionRepository;

	@Autowired
	PlantillaCopiaOficioRepository plantillaCopiaOficioRepository;

	@Autowired
	PlantillaOficioRepository plantillaOficioRepository;
	
	@Autowired
	AnuenciaObservacionRepository anuenciaObservacionRepository;
	
	@Autowired
	EstatusObservacionRepository estatusObservacionRepository;

	@Autowired
	PlantillaDictamenVistoBuenoRepository plantillaDictVbRepository;
	
	@Autowired
	PlantillaSolicitudRepository plantillaSolicitudRepository;
	
	@Autowired
	UsuarioConCopiaRepository usuarioConCopiaRepository;
	
	@Autowired
	PlantillaOficioRespuestaConCopiaRepository plantillaRepository;
	
	@Autowired
	AnuenciaLoteRepository anuenciaLoteRepository;
	
	@Autowired
	AnuenciaDocumentoRepository anuenciaDocumentoRepository;
	
	@Override
	public Map<String, String> getReporte(Long idAnuencia, Long idPlantillaDicVb, String esDetallado, boolean savePDF)
			throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {
		//dictamen
		File rutaJasper = null;
		File rutaImagenLogo = null;
		File rutaImagenFondo = new File(AnuenciaHome.pathImagen + AnuenciaHome.FONDO_REPORTE);
		File rutaImagenMarcaAguaPre = null;
		Optional<Anuencia> anuencia = null;
		Anuencia anuenciaPreview = new Anuencia();
		Optional<PlantillaDictamenVistoBueno> plantilla = null;
		List<AnuenciaLote> listaLotes = new ArrayList<>();
		List<LoteDocumentosAnuencia> listaAnexoLotes = new ArrayList<>(); 
		
		Map<String, String> map = new HashMap<String, String>();

		if (idAnuencia != null) {
			// Obtener ruta del archivo.
			anuencia = anuenciaRepository.findById(idAnuencia);
			
			rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + anuencia.get().getEstatusAnuencia().getCodigo() + AnuenciaHome.PNG);

			if (anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN)) {

				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.DICTAMENJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + anuencia.get().getLogoDictamen());

			} else if (anuencia.get().getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {

				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.VISTOBUENOJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + anuencia.get().getLogoVistoBueno());

			} else {
				throw new RuntimeException("Ocurrio un error al recuperar el reporte.");
			}

		}else {
			rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + AnuenciaHome.MARCA_AGUA_PRE);
			
			EstatusAnuencia estatus = new EstatusAnuencia();
			estatus.setCodigo("XXXX");
			
			plantilla = this.plantillaDictVbRepository.findById(idPlantillaDicVb);
			anuenciaPreview = this.getAnuencia();
			
			anuenciaPreview.setUsuarioSolicitante(plantilla.get().getUsuarioEncabezado());
			anuenciaPreview.setCatalogoEntidade(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getCatalogoEntidades());
			
			if (plantilla.get().getTipo().equals(DICTAMEN)) {
				TipoAnuencia tipo = new TipoAnuencia();
				tipo.setCodigo(DICTAMEN);
				anuenciaPreview.setTipoAnuencia(tipo);
				
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.DICTAMENJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + plantilla.get().getLogo().getNombre());
				
				String direccionDictamen = plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() +" "+ plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() + " C.P." +
						plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() + " "+  plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " + 
						(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null ? plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion(): null);
						 
				// HEADER REPORTE DICTAMEN
				anuenciaPreview.setLogoDictamen(plantilla.get().getLogo().getNombre());
				anuenciaPreview.setUsuarioEncabezadoDictamen(plantilla.get().getUsuarioEncabezado().getTituloAbreviado() + plantilla.get().getUsuarioEncabezado().getNombreCompleto());
				anuenciaPreview.setPuestoUsuarioDictamen(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());
				
				// HEADER FOOTER DICTAMEN
				anuenciaPreview.setDireccionDictamen(direccionDictamen);
				anuenciaPreview.setTelefonoDictamen(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
				anuenciaPreview.setNumeroExtDictamen(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				
				String fechaOficioSolicitud = new SimpleDateFormat("dd 'de' MMMM 'del' yyyy").format(new Date());
				
				anuenciaPreview.setFundamentoLegalDictamen(plantilla.get().getFundamentoLegal().replace("$F{NUMEROOFICIOSOLICITUD}", anuenciaPreview.getNumeroOficioSolicitud()).replace("$F{FECHAOFICIOSOLICITUD}", fechaOficioSolicitud));
				anuenciaPreview.setPiePlantillaDictamen(plantilla.get().getPiePlantilla());
				anuenciaPreview.setNotaPlantillaDictamen(plantilla.get().getNotaPlantilla());
//				---------------------------------------------------------------------------------------------------------
//				ORIGINAL
//				anuenciaPreview.setDictamenPlantillaDictamen(plantilla.get().getDictamen());
//				CAMBIO
				anuenciaPreview = this.setDictamenPlantillaCompraContratacion(anuenciaPreview, plantilla.get());
//				---------------------------------------------------------------------------------------------------------
			}else if(plantilla.get().getTipo().equals(VISTOBUENO)) {
				
				TipoAnuencia tipo = new TipoAnuencia();
				tipo.setCodigo(VISTOBUENO);
				anuenciaPreview.setTipoAnuencia(tipo);
				
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.VISTOBUENOJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + plantilla.get().getLogo().getNombre());
				
				String direccionVistoBueno = plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() +" "+ plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() + " C.P." +
						plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() + " "+  plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " + 
						(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null ? plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():null);
						 
				//ENCABEZADO DEL REPORTE VB
				anuenciaPreview.setLogoVistoBueno(plantilla.get().getLogo().getNombre());
				anuenciaPreview.setUsuarioEncabezadoVistoBueno(plantilla.get().getUsuarioEncabezado().getTituloAbreviado() + plantilla.get().getUsuarioEncabezado().getNombreCompleto());
				anuenciaPreview.setPuestoUsuarioVistoBueno(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());	

				anuenciaPreview.setDireccionVistoBueno(direccionVistoBueno);
				anuenciaPreview.setTelefonoVistoBueno(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
				anuenciaPreview.setNumeroExtVistoBueno(plantilla.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				

				String fechaOficioSolicitud = new SimpleDateFormat("dd 'de' MMMM 'del' yyyy").format(new Date());
				
				anuenciaPreview.setFundamentoLegalVistoBueno(plantilla.get().getFundamentoLegal().replace("$F{NUMEROOFICIOSOLICITUD}", anuenciaPreview.getNumeroOficioSolicitud()).replace("$F{FECHAOFICIOSOLICITUD}", fechaOficioSolicitud));
				anuenciaPreview.setPiePlantillaVistoBueno(plantilla.get().getPiePlantilla());
				anuenciaPreview.setNotaPlantillaVistoBueno(plantilla.get().getNotaPlantilla());
//				---------------------------------------------------------------------------------------------------------
//				ORIGINAL
//				anuenciaPreview.setDictamenPlantillaVistoBueno(plantilla.get().getDictamen());
//				CAMBIO
				anuenciaPreview = this.setDictamenPlantillaCompraContratacion(anuenciaPreview, plantilla.get());
//				---------------------------------------------------------------------------------------------------------
			}
			
		}
			// LECTURA DEL JASPER COMPILADO
			JasperReport report = (JasperReport) JRLoader.loadObjectFromFile(rutaJasper.getAbsolutePath());

			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("logo", rutaImagenLogo.getAbsolutePath());
			parametros.put("fondo", rutaImagenFondo.getAbsolutePath());
			parametros.put("marcaAguaPreVisualizacion", rutaImagenMarcaAguaPre !=null ? rutaImagenMarcaAguaPre.getAbsolutePath(): null);
			parametros.put("styleDir", AnuenciaHome.pathReporte);
			parametros.put("esDetallado", esDetallado);

			if(anuencia != null) {
				 listaLotes = anuenciaLoteRepository.findByAnuenciaAndActivo(anuencia.get(), true);
			}
			
			// SE ENVIA COMO PARAMETRO JRBeanCollectionDataSource para la lista de lotes.
			parametros.put("listaLotes", new JRBeanCollectionDataSource(anuencia != null? listaLotes: anuenciaPreview.getLotes()));

			List<Object> arrayList = new ArrayList<Object>();
			arrayList.add(anuencia != null ? anuencia.get(): anuenciaPreview);
			// Impresion del reporte.
			JasperPrint jasperPrint = JasperFillManager.fillReport(report, parametros,
					new JRBeanCollectionDataSource(arrayList));

			map.put("pdf", Base64.getEncoder().encodeToString(JasperExportManager.exportReportToPdf(jasperPrint)));

			return map;
	
	}
	
	@Override
	public Anuencia setDictamenPlantillaCompraContratacion(Anuencia anuenciaPreview, PlantillaDictamenVistoBueno plantilla) {
		String strTipo = plantilla.getTipo();
		String strCadena = "compra";
		
		if (!anuenciaPreview.getLotes().isEmpty()) {
			String strCodigo = ((AnuenciaLote)anuenciaPreview.getLotes().toArray()[0]).getPartida().getCodigo();
			if (!strCodigo.isEmpty())
				if (String.valueOf(strCodigo.charAt(0)).equalsIgnoreCase("x"))
					strCadena = "contratación";
		}
		
		if (strTipo.equals(DICTAMEN)) {
			anuenciaPreview.setDictamenPlantillaDictamen(plantilla.getDictamen().replace("$F{COMPRACONTRATACION}", strCadena));
		} else if(strTipo.equals(VISTOBUENO)) {
			anuenciaPreview.setDictamenPlantillaVistoBueno(plantilla.getDictamen().replace("$F{COMPRACONTRATACION}", strCadena));
		}
		
		return anuenciaPreview;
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

	/**
	 * Impresiones de reporte
	 */
	@Override
	public Map<String, String> getReporteOficios(Long idAnuencia,Long idPlantilla, boolean savePDF )
			throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {
		File rutaJasper = null;
		//String claveConCopia = "";
		File rutaImagenFondo = new File(AnuenciaHome.pathImagen + AnuenciaHome.FONDO_REPORTE);
		File rutaImagenMarcaAguaPre = null;
		Optional<Anuencia> anuencia = null;
		Anuencia anuenciaPreview = new Anuencia();
		String cadenaConCopia = "";
		
		Optional<PlantillaOficio> plantillaOficio = null;
		
		 List<PlantillaOficioRespuestaConCopia> listaConCopiaOficio = new ArrayList<PlantillaOficioRespuestaConCopia>();
		 List<PlantillaOficioRespuestaConCopia> listaConCopiaOficioSend = new ArrayList<PlantillaOficioRespuestaConCopia>();
		 
		Map<String, Object> parametros = new HashMap<String, Object>();
		List<Object> anuenciaDataSource = new ArrayList<Object>();
		File rutaImagenLogo = null;
		Map<String, String> mapReporteOficio = new HashMap<String, String>();

		
		if(idAnuencia != null) {
			 anuencia = anuenciaRepository.findById(idAnuencia);
			 
				if (!anuencia.isPresent())
					throw new RuntimeException("No se encontro la anuencia  => " + idAnuencia);
				
				rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + anuencia.get().getEstatusAnuencia().getCodigo() + AnuenciaHome.PNG);
				
				
				if (anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN)) {

					rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIODICTAMENJASPER);
					rutaImagenLogo = new File(AnuenciaHome.pathImagen + anuencia.get().getLogoOficioDictamen());

				} else if (anuencia.get().getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {

					rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIOVBJASPER);
					rutaImagenLogo = new File(AnuenciaHome.pathImagen + anuencia.get().getLogoOficioVb());

				} 
				
		}else {
			
			rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + AnuenciaHome.MARCA_AGUA_PRE);
			
			EstatusAnuencia estatus = new EstatusAnuencia();
			estatus.setCodigo("XXXX");
			
			plantillaOficio = this.plantillaOficioRepository.findById(idPlantilla);
		
			listaConCopiaOficio = this.plantillaRepository.findByPlantillaOficioOrderByOrdenAsc(plantillaOficio.get());
			
			if (!CollectionUtils.isEmpty(listaConCopiaOficio)) { 
				for (PlantillaOficioRespuestaConCopia data : listaConCopiaOficio) {
					cadenaConCopia += "||" +"#"+   data.getTitulo() +"#"+  data.getNombreCompleto() +"#"+  data.getCargo()+"#"+ "||";
				}	
			}
			
			anuenciaPreview.setUsuarioSolicitante(plantillaOficio.get().getUsuarioEncabezado());
			anuenciaPreview.setCatalogoEntidade(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa() != null ? plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCatalogoEntidades() : null);
			anuenciaPreview.setFechaSolicitud(new Date());
			anuenciaPreview.setNumeroOficioRespuestaAnuencia("XXXXX-XXX-XXXX");
			anuenciaPreview.setNumeroOficioSolicitud("XXX-XXX");
			anuenciaPreview.setNumeroAutorizacionAnuencia("XXX-XXXX-XXX");
			anuenciaPreview.setEstatusAnuencia(estatus);
			anuenciaPreview.setAnuenciaOficioRespuestaConCopia(cadenaConCopia != "" && cadenaConCopia != null ? cadenaConCopia:null);
			
			
			if (plantillaOficio.get().getTipo().equals(DICTAMEN)) {
				String direccionOficionDictamen = null;
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIODICTAMENJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + plantillaOficio.get().getLogo().getNombre());
				
				anuenciaPreview.setUsuarioEncabezadoOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getTituloAbreviado() + 
						plantillaOficio.get().getUsuarioEncabezado().getNombreCompleto());
				anuenciaPreview.setPuestoUsuarioOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());
				
				if(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa() != null) {
					direccionOficionDictamen = plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() +" "+ plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() + " C.P." +
							plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() + " "+  plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " +
							(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null?plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():null);
					
					anuenciaPreview.setTelefonoOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
					anuenciaPreview.setNumeroExtOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				}
				
				anuenciaPreview.setDireccionOficioDictamen(direccionOficionDictamen);
				anuenciaPreview.setContenidoPlantillaOficioDictamen(plantillaOficio.get().getContenidoPlantilla().replace("$F{NUMEROOFICIOSOLICITUD}", anuenciaPreview.getNumeroOficioSolicitud()).replace("$F{NUMEROANUENCIA}", anuenciaPreview.getNumeroAutorizacionAnuencia()));
				
			}else if(plantillaOficio.get().getTipo().equals(VISTOBUENO)) {
				String direccionOficionVb = null;
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIOVBJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + plantillaOficio.get().getLogo().getNombre());
				
				anuenciaPreview.setLogoOficioVb(plantillaOficio.get().getLogo().getNombre());
				anuenciaPreview.setUsuarioEncabezadoOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getTituloAbreviado() + 
						plantillaOficio.get().getUsuarioEncabezado().getNombreCompleto());
				anuenciaPreview.setPuestoUsuarioOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());

				if(plantillaOficio.get().getUsuarioEncabezado() != null) {

					direccionOficionVb = plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() +" "+ plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() + " C.P." +
							plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() + " "+  plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " 
							+ (plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio()!= null ? plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():null);
					anuenciaPreview.setTelefonoOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
					anuenciaPreview.setNumeroExtOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				}
				
				//FOOOTER DEL REPORTE OFICIO VB
				anuenciaPreview.setDireccionOficioVistoBueno(direccionOficionVb);
				anuenciaPreview.setContenidoPlantillaOficioVistoBueno(plantillaOficio.get().getContenidoPlantilla().replace("$F{NUMEROOFICIOSOLICITUD}", anuenciaPreview.getNumeroOficioSolicitud()).replace("$F{NUMEROANUENCIA}", anuenciaPreview.getNumeroAutorizacionAnuencia()));
			}	
		}
	
	
		if(anuencia != null) {
			if(anuencia.get().getAnuenciaOficioRespuestaConCopia() != null) {
				cadenaConCopia = anuencia.get().getAnuenciaOficioRespuestaConCopia();
			}
			
		} else if(anuenciaPreview.getAnuenciaOficioRespuestaConCopia() != null) {
			cadenaConCopia = anuenciaPreview.getAnuenciaOficioRespuestaConCopia();
		}

		if(cadenaConCopia != null && cadenaConCopia != "") {
			String[] cadenaSplitRow = cadenaConCopia.split(Pattern.quote("||".trim()));
			
			for (String splitCadena : cadenaSplitRow) {
				PlantillaOficioRespuestaConCopia obj = new PlantillaOficioRespuestaConCopia();
				
				if(splitCadena.length() > 2) {
					String[] splitResult = null;
					splitResult = splitCadena.split(Pattern.quote("#".trim()));
					
					if(splitResult.length > 2) {
						obj.setTitulo(splitResult[1]);
						obj.setNombreCompleto(splitResult[2]);
						obj.setCargo(splitResult[3]);
					}
					
					listaConCopiaOficioSend.add(obj);
				}
			}	
		}
				
		parametros.put("logo", rutaImagenLogo.getAbsolutePath());
		parametros.put("fondo", rutaImagenFondo.getAbsolutePath());
		parametros.put("marcaAguaPreVisualizacion", rutaImagenMarcaAguaPre !=null ? rutaImagenMarcaAguaPre.getAbsolutePath(): null);
		parametros.put("listaConCopia", new JRBeanCollectionDataSource(listaConCopiaOficioSend));
		//parametros.put("codigoCCP", claveConCopia.toUpperCase());

		anuenciaDataSource.add(anuencia != null ?anuencia.get() :anuenciaPreview);

		// Envio de datasource al reporte para su respectiva impresion.

		mapReporteOficio.put("pdf",
				Base64.getEncoder()
						.encodeToString(JasperExportManager.exportReportToPdf(JasperFillManager.fillReport(
								(JasperReport) JRLoader.loadObjectFromFile(rutaJasper.getAbsolutePath()), parametros,
								new JRBeanCollectionDataSource(anuenciaDataSource)))));

		return mapReporteOficio;
	}
	
	
	/**
	 * Impresiones de reporte
	 */
	@Override
	public Map<String, String> getReporteOficiosEnAusencia(Long idAnuencia,Long idPlantilla)
			throws JRException, ClassNotFoundException, IllegalAccessException, InstantiationException {
		File rutaJasper = null;
		//String claveConCopia = "";
		File rutaImagenFondo = new File(AnuenciaHome.pathImagen + AnuenciaHome.FONDO_REPORTE);
		File rutaImagenMarcaAguaPre = null;
		Optional<Anuencia> anuencia = null;
		Anuencia anuenciaPreview = new Anuencia();
		String cadenaConCopia = "";
		
		Optional<PlantillaOficio> plantillaOficio = null;
		
		 List<PlantillaOficioRespuestaConCopia> listaConCopiaOficio = new ArrayList<PlantillaOficioRespuestaConCopia>();
		 List<PlantillaOficioRespuestaConCopia> listaConCopiaOficioSend = new ArrayList<PlantillaOficioRespuestaConCopia>();
		 
		Map<String, Object> parametros = new HashMap<String, Object>();
		List<Object> anuenciaDataSource = new ArrayList<Object>();
		File rutaImagenLogo = null;
		Map<String, String> mapReporteOficio = new HashMap<String, String>();

		
		if(idAnuencia != null) {
			 anuencia = anuenciaRepository.findById(idAnuencia);
			 
				if (!anuencia.isPresent())
					throw new RuntimeException("No se encontro la anuencia  => " + idAnuencia);
				
				rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + anuencia.get().getEstatusAnuencia().getCodigo() + AnuenciaHome.PNG);
				
				
				if (anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN)) {

					rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIODICTAMENENAUSENCIAJASPER);
					rutaImagenLogo = new File(AnuenciaHome.pathImagen + anuencia.get().getLogoOficioDictamen());

				} else if (anuencia.get().getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {

					rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIOVBENAUSENCIAJASPER);
					rutaImagenLogo = new File(AnuenciaHome.pathImagen + anuencia.get().getLogoOficioVb());

				} 
				
		}else {
			
			rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + AnuenciaHome.MARCA_AGUA_PRE);
			
			EstatusAnuencia estatus = new EstatusAnuencia();
			estatus.setCodigo("XXXX");
			
			plantillaOficio = this.plantillaOficioRepository.findById(idPlantilla);
		
			listaConCopiaOficio = this.plantillaRepository.findByPlantillaOficioOrderByOrdenAsc(plantillaOficio.get());
			
			if (!CollectionUtils.isEmpty(listaConCopiaOficio)) { 
				for (PlantillaOficioRespuestaConCopia data : listaConCopiaOficio) {
					cadenaConCopia += "||" +"#"+   data.getTitulo() +"#"+  data.getNombreCompleto() +"#"+  data.getCargo()+"#"+ "||";
				}	
			}
			
			anuenciaPreview.setUsuarioSolicitante(plantillaOficio.get().getUsuarioEncabezado());
			anuenciaPreview.setCatalogoEntidade(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa() != null ? plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCatalogoEntidades() : null);
			anuenciaPreview.setFechaSolicitud(new Date());
			anuenciaPreview.setNumeroOficioRespuestaAnuencia("XXXXX-XXX-XXXX");
			anuenciaPreview.setNumeroOficioSolicitud("XXX-XXX");
			anuenciaPreview.setNumeroAutorizacionAnuencia("XXX-XXXX-XXX");
			anuenciaPreview.setEstatusAnuencia(estatus);
			anuenciaPreview.setAnuenciaOficioRespuestaConCopia(cadenaConCopia != "" && cadenaConCopia != null ? cadenaConCopia:null);
			
			
			if (plantillaOficio.get().getTipo().equals(DICTAMEN)) {
				String direccionOficionDictamen = null;
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIODICTAMENENAUSENCIAJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + plantillaOficio.get().getLogo().getNombre());
				
				anuenciaPreview.setUsuarioEncabezadoOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getTituloAbreviado() + 
						plantillaOficio.get().getUsuarioEncabezado().getNombreCompleto());
				anuenciaPreview.setPuestoUsuarioOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());
				
				if(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa() != null) {
					direccionOficionDictamen = plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() +" "+ plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() + " C.P." +
							plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() + " "+  plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " +
							(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio() != null?plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():null);
					
					anuenciaPreview.setTelefonoOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
					anuenciaPreview.setNumeroExtOficioDictamen(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				}
				
				anuenciaPreview.setDireccionOficioDictamen(direccionOficionDictamen);
				anuenciaPreview.setContenidoPlantillaOficioDictamen(plantillaOficio.get().getContenidoPlantilla().replace("$F{NUMEROOFICIOSOLICITUD}", anuenciaPreview.getNumeroOficioSolicitud()).replace("$F{NUMEROANUENCIA}", anuenciaPreview.getNumeroAutorizacionAnuencia()));
				
			}else if(plantillaOficio.get().getTipo().equals(VISTOBUENO)) {
				String direccionOficionVb = null;
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.OFICIOVBENAUSENCIAJASPER);
				rutaImagenLogo = new File(AnuenciaHome.pathImagen + plantillaOficio.get().getLogo().getNombre());
				
				anuenciaPreview.setLogoOficioVb(plantillaOficio.get().getLogo().getNombre());
				anuenciaPreview.setUsuarioEncabezadoOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getTituloAbreviado() + 
						plantillaOficio.get().getUsuarioEncabezado().getNombreCompleto());
				anuenciaPreview.setPuestoUsuarioOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getPuesto());

				if(plantillaOficio.get().getUsuarioEncabezado() != null) {

					direccionOficionVb = plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCalle() +" "+ plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getColonia() + " C.P." +
							plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getCodigoPostal() + " "+  plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getLocalidad() + " " 
							+ (plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio()!= null ? plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():null);
					anuenciaPreview.setTelefonoOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getTelefonoOficina());
					anuenciaPreview.setNumeroExtOficioVistoBueno(plantillaOficio.get().getUsuarioEncabezado().getAreaAdministrativa().getExtension());
				}
				
				//FOOOTER DEL REPORTE OFICIO VB
				anuenciaPreview.setDireccionOficioVistoBueno(direccionOficionVb);
				anuenciaPreview.setContenidoPlantillaOficioVistoBueno(plantillaOficio.get().getContenidoPlantilla().replace("$F{NUMEROOFICIOSOLICITUD}", anuenciaPreview.getNumeroOficioSolicitud()).replace("$F{NUMEROANUENCIA}", anuenciaPreview.getNumeroAutorizacionAnuencia()));
			}	
		}
	
	
		if(anuencia != null) {
			if(anuencia.get().getAnuenciaOficioRespuestaConCopia() != null) {
				cadenaConCopia = anuencia.get().getAnuenciaOficioRespuestaConCopia();
			}
			
		} else if(anuenciaPreview.getAnuenciaOficioRespuestaConCopia() != null) {
			cadenaConCopia = anuenciaPreview.getAnuenciaOficioRespuestaConCopia();
		}

		if(cadenaConCopia != null && cadenaConCopia != "") {
			String[] cadenaSplitRow = cadenaConCopia.split(Pattern.quote("||".trim()));
			
			for (String splitCadena : cadenaSplitRow) {
				PlantillaOficioRespuestaConCopia obj = new PlantillaOficioRespuestaConCopia();
				
				if(splitCadena.length() > 2) {
					String[] splitResult = null;
					splitResult = splitCadena.split(Pattern.quote("#".trim()));
					
					if(splitResult.length > 2) {
						obj.setTitulo(splitResult[1]);
						obj.setNombreCompleto(splitResult[2]);
						obj.setCargo(splitResult[3]);
					}
					
					listaConCopiaOficioSend.add(obj);
				}
			}	
		}
				
		parametros.put("logo", rutaImagenLogo.getAbsolutePath());
		parametros.put("fondo", rutaImagenFondo.getAbsolutePath());
		parametros.put("marcaAguaPreVisualizacion", rutaImagenMarcaAguaPre !=null ? rutaImagenMarcaAguaPre.getAbsolutePath(): null);
		parametros.put("listaConCopia", new JRBeanCollectionDataSource(listaConCopiaOficioSend));
		//parametros.put("codigoCCP", claveConCopia.toUpperCase());

		anuenciaDataSource.add(anuencia != null ?anuencia.get() :anuenciaPreview);

		// Envio de datasource al reporte para su respectiva impresion.

		mapReporteOficio.put("pdf",
				Base64.getEncoder()
						.encodeToString(JasperExportManager.exportReportToPdf(JasperFillManager.fillReport(
								(JasperReport) JRLoader.loadObjectFromFile(rutaJasper.getAbsolutePath()), parametros,
								new JRBeanCollectionDataSource(anuenciaDataSource)))));

		return mapReporteOficio;
	}
	
	
	/**
	 * Impresiones de oficio firmados
	 */
	@Override
	public Map<String, String> getOficiosFirmados(Long idAnuencia) throws  IOException{
		
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);

		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontro la anuencia con Id: " + idAnuencia);
		}
		
		TipoDocumento tipoDocumento = new TipoDocumento();
		tipoDocumento.setDescripcion("DOCUMENTOS_FIRMADOS");
		
		Documento documento = new Documento();
		documento.setTipo(tipoDocumento);
		documento.setCodigo("10");
		
		AnuenciaDocumentoRequerido anuenciaDocumentoRequerido  = new AnuenciaDocumentoRequerido();
		anuenciaDocumentoRequerido.setDocumento(documento);
		
		AnuenciaDocumento anuenciaDocumentoSearch = new AnuenciaDocumento();
		anuenciaDocumentoSearch.setAnuencia(anuencia.get());
		anuenciaDocumentoSearch.setDocumentoRequerido(anuenciaDocumentoRequerido);
		
		List<AnuenciaDocumento> anuenciaDocumentos = anuenciaDocumentoRepository.findAll(Example.of(anuenciaDocumentoSearch));


		// Envio del documento para su respectiva impresion.
		
		Map<String, String> mapReporteOficio = new HashMap<String, String>();
		
		mapReporteOficio.put("pdf", 
				Base64.getEncoder()
				.encodeToString(Files.readAllBytes(Paths
				.get(AnuenciaHome.pathFileDocumentos).resolve(anuenciaDocumentos.get(0).getRutaDocumento()).toAbsolutePath())));

		return mapReporteOficio;
	}
	
	/**
	 * Impresiones de oficio firmados
	 */
	@Override
	public Map<String, String> getOficioRespuestaCGMAIG(Long idAnuencia) throws  IOException{
		
		Optional<Anuencia> anuencia = anuenciaRepository.findById(idAnuencia);

		if (!anuencia.isPresent()) {
			throw new RuntimeException("No se encontro la anuencia con Id: " + idAnuencia);
		}
		
		TipoDocumento tipoDocumento = new TipoDocumento();
		tipoDocumento.setDescripcion("DOCUMENTOS_FIRMADOS");
		
		Documento documento = new Documento();
		documento.setTipo(tipoDocumento);
		documento.setCodigo("41");
		
		AnuenciaDocumentoRequerido anuenciaDocumentoRequerido  = new AnuenciaDocumentoRequerido();
		anuenciaDocumentoRequerido.setDocumento(documento);
		
		AnuenciaDocumento anuenciaDocumentoSearch = new AnuenciaDocumento();
		anuenciaDocumentoSearch.setAnuencia(anuencia.get());
		anuenciaDocumentoSearch.setDocumentoRequerido(anuenciaDocumentoRequerido);
		
		Optional<AnuenciaDocumento> anuenciaDocumento = anuenciaDocumentoRepository.findOne(Example.of(anuenciaDocumentoSearch));
		
		if (!anuenciaDocumento.isPresent()) {
			throw new RuntimeException("No se encontro oficio adjunto");
		}


		// Envio del documento para su respectiva impresion.
		
		Map<String, String> mapReporteOficio = new HashMap<String, String>();
		
		mapReporteOficio.put("pdf", 
				Base64.getEncoder()
				.encodeToString(Files.readAllBytes(Paths
				.get(AnuenciaHome.pathFileDocumentos).resolve(anuenciaDocumento.get().getRutaDocumento()).toAbsolutePath())));

		return mapReporteOficio;
	}

	@Override
	public Map<String, String> getReporteSolicitud(Long idAnuencia, Long idPlantilla, String esDetallado) throws JRException {
		File rutaJasper = null;
		File rutaImagenLogo = null;
		File rutaImagenFondo = new File(AnuenciaHome.pathImagen + AnuenciaHome.FONDO_REPORTE);
		File rutaImagenMarcaAguaPre = null;
		Optional<Anuencia> anuencia = null;
		Anuencia anuenciaPreview = new Anuencia();
		List<AnuenciaObservacion> observacionesRechazadas  = new ArrayList<AnuenciaObservacion>();
		List<UsuarioConCopia> listaConsultaCC = new ArrayList<UsuarioConCopia>();
		String cadenaConCopia = "";
		List<PlantillaOficioRespuestaConCopia> listaConCopiaOficio = new ArrayList<PlantillaOficioRespuestaConCopia>();
		List<AnuenciaLote> listaLotes = new ArrayList<>();
		//solicitud		
		if(idAnuencia != null) {
			anuencia = anuenciaRepository.findById(idAnuencia);
			// listaConsultaCC = usuarioConCopiaRepository.findByUsuario(anuencia.get().getUsuarioSolicitante());			
			// Obtener ruta del archivo.			
			//rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + anuencia.get().getEstatusAnuencia().getCodigo() + AnuenciaHome.PNG);
			
			rutaImagenLogo = new File(AnuenciaHome.pathLogosDependencia + anuencia.get().getLogoSolicitud());
			rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + anuencia.get().getEstatusAnuencia().getCodigo() + AnuenciaHome.PNG);

			if (anuencia.get().getTipoAnuencia().getCodigo().equals(DICTAMEN)) {
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.SOLICITUDDICTAMENJASPER);
			} else if (anuencia.get().getTipoAnuencia().getCodigo().equals(VISTOBUENO)) {
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.SOLICITUDVISTOBUENOJASPER);
			} else {
				throw new RuntimeException("Ocurrio un error al recuperar el reporte.");
			}			
			cadenaConCopia = anuencia.get().getAnuenciaConCopiaSolicitud();
			
			Optional<EstatusObservacion> estatusRechazada = this.estatusObservacionRepository.findByCodigo(RECHAZADA);
			
			//APARTADO PARA LA CONSULTA DE OBSERVACIONES RECHAZADAS.
			observacionesRechazadas = this.anuenciaObservacionRepository.findByAnuenciaAndEstatusObservacion(anuencia.get(), estatusRechazada.get());
		}else {
			anuenciaPreview = this.getAnuencia();
			rutaImagenMarcaAguaPre = new File(AnuenciaHome.pathImagen + AnuenciaHome.MARCA_AGUA_PRE);
			rutaImagenLogo = new File(AnuenciaHome.pathImagen + AnuenciaHome.IMAGENPREVIEW);
			
			Optional<PlantillaSolicitud> plantillaSolicitudDictamen = plantillaSolicitudRepository.findById(idPlantilla);
			
			listaConCopiaOficio = this.plantillaRepository.findByPlantillaSolicitud(plantillaSolicitudDictamen.get());
			
			if (!CollectionUtils.isEmpty(listaConCopiaOficio)) { 
				for (PlantillaOficioRespuestaConCopia data : listaConCopiaOficio) {
					cadenaConCopia += "||" +"#"+   data.getTitulo() +"#"+  data.getNombreCompleto() +"#"+  data.getCargo()+"#"+ "||";
				}	
			}
			
			String direccionOficioSolicitud = anuenciaPreview.getCatalogoAreaAdministrativa().getCalle() +" "+ anuenciaPreview.getCatalogoAreaAdministrativa().getColonia() + " C.P." +
					anuenciaPreview.getCatalogoAreaAdministrativa().getCodigoPostal() + " "+ anuenciaPreview.getCatalogoAreaAdministrativa().getLocalidad() + " " + 
					(anuenciaPreview.getCatalogoAreaAdministrativa().getMunicipio() != null ? anuenciaPreview.getCatalogoAreaAdministrativa().getMunicipio().getEntidadFederativa().getDescripcion():null);
						
			anuenciaPreview.setDireccionOficioSolicitud(direccionOficioSolicitud);
			anuenciaPreview.setTelefonoOficioSolicitud(anuenciaPreview.getCatalogoAreaAdministrativa().getTelefonoOficina());
			anuenciaPreview.setNombreDestinatarioSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatario().getTituloAbreviado() + " " + plantillaSolicitudDictamen.get().getUsuarioDestinatario().getNombreCompleto());
			anuenciaPreview.setPuestoDestinatarioSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatario().getAreaAdministrativa().getPuesto());
			anuenciaPreview.setNombreDestinatarioAtencionSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatario().getTituloAbreviado() + " " +  plantillaSolicitudDictamen.get().getUsuarioDestinatarioAtencion().getNombreCompleto());
			anuenciaPreview.setPuestoDestinatarioAtencionSolicitud(plantillaSolicitudDictamen.get().getUsuarioDestinatarioAtencion().getAreaAdministrativa().getPuesto());
			anuenciaPreview.setAnuenciaOficioRespuestaConCopia(cadenaConCopia != "" && cadenaConCopia != null ? cadenaConCopia:null);
						
			if(plantillaSolicitudDictamen.get().getTipo().equals(PlantillaSolicitud.SOLICITUD_DICTAMEN)) {			
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.SOLICITUDDICTAMENJASPER);
				/*String strSolicitudPlantilla = getCuerpoPlantillaSolicitudAquisicionContratacion(anuencia.get(), plantillaSolicitudDictamen.get());
				anuenciaPreview.setCuerpoPlantillaSolicitudDictamen(strSolicitudPlantilla);*/
				anuenciaPreview.setCuerpoPlantillaSolicitudDictamen(plantillaSolicitudDictamen.get().getCuerpoPlantilla());
				anuenciaPreview.setNotaPlantillaSolicitudDictamen(plantillaSolicitudDictamen.get().getNota());
			}else if(plantillaSolicitudDictamen.get().getTipo().equals(PlantillaSolicitud.SOLICITUD_VISTOBUENO)) {				
				rutaJasper = new File(AnuenciaHome.pathReporte + AnuenciaHome.SOLICITUDVISTOBUENOJASPER);
				anuenciaPreview.setCuerpoPlantillaSolicitudVb(plantillaSolicitudDictamen.get().getCuerpoPlantilla());
				anuenciaPreview.setNotaPlantillaSolicitudVb(plantillaSolicitudDictamen.get().getNota());
			}
		
		}
		
		if(cadenaConCopia != null && cadenaConCopia != "") {
			String[] cadenaSplitRow = cadenaConCopia.split(Pattern.quote("||".trim()));
			
			for (String splitCadena : cadenaSplitRow) {
				UsuarioConCopia obj = new UsuarioConCopia();
				
				if(splitCadena.length() > 2) {
					String[] splitResult = null;
					splitResult = splitCadena.split(Pattern.quote("#".trim()));
					
					if(splitResult.length > 2) {
						obj.setTitulo(splitResult[1]);
						obj.setNombre(splitResult[2]);
						obj.setCargo(splitResult[3]);
					}
					
					listaConsultaCC.add(obj);
				}
			}	
		}
		
		// LECTURA DEL JASPER COMPILADO
		JasperReport report = (JasperReport) JRLoader.loadObjectFromFile(rutaJasper.getAbsolutePath());

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("logo", rutaImagenLogo.getAbsolutePath());
		parametros.put("fondo", rutaImagenFondo.getAbsolutePath());
		parametros.put("marcaAguaPreVisualizacion", rutaImagenMarcaAguaPre !=null ? rutaImagenMarcaAguaPre.getAbsolutePath(): null);
		parametros.put("esDetallado", esDetallado);
		
		if(anuencia != null) {
			 listaLotes = anuenciaLoteRepository.findByAnuenciaAndActivo(anuencia.get(), true);
		}
		
		// SE ENVIA COMO PARAMETRO JRBeanCollectionDataSource para la lista de lotes.
		parametros.put("listaLotes", new JRBeanCollectionDataSource(anuencia != null? listaLotes: anuenciaPreview.getLotes()));
		parametros.put("listaConCopia", new JRBeanCollectionDataSource(listaConsultaCC));
		parametros.put("observacionesRechazadas", new JRBeanCollectionDataSource(observacionesRechazadas));
		parametros.put("styleDir", AnuenciaHome.pathReporte);

		List<Object> arrayList = new ArrayList<Object>();
		arrayList.add(anuencia != null ? anuencia.get(): anuenciaPreview);

		// Impresion del reporte.
		JasperPrint jasperPrint = JasperFillManager.fillReport(report, parametros,
				new JRBeanCollectionDataSource(arrayList));

		Map<String, String> map = new HashMap<String, String>();
		map.put("pdf", Base64.getEncoder().encodeToString(JasperExportManager.exportReportToPdf(jasperPrint)));

		return map;
	}
	
	private Anuencia getAnuencia() {
		
		EntidadFederativa entidad = new EntidadFederativa();
		entidad.setId(0L);
		entidad.setDescripcion("xxxxx");
		
		Municipio municipio = new Municipio();
		municipio.setId(0l);
		municipio.setEntidadFederativa(entidad);
		municipio.setDescripcion("xxxxx");
		
		CatalogoAreaAdministrativa admin = new CatalogoAreaAdministrativa();
		admin.setId(0L);
		admin.setCalle("xxx");
		admin.setCodigoPostal("00");
		admin.setColonia("xxx");
		admin.setExtension("xxx");
		admin.setFax("000");
		admin.setLocalidad("xxx");
		admin.setNumero("000");
		admin.setTelefonoOficina("000-111-1111");
		admin.setMunicipio(municipio);
		admin.setPuesto("XXXX-XXX-XXXX");
		
		User usuario = new User();
		usuario.setId(0L);
		usuario.setNombreUsuario("xxxxxxxxxx");
		usuario.setAreaAdministrativa(admin);
		EstatusAnuencia estatus = new EstatusAnuencia();
		estatus.setCodigo("xxxxxxxx");
		
		Anuencia anuenciaPreview = new Anuencia();
		
		anuenciaPreview.setFechaSolicitud(new Date());
		anuenciaPreview.setFechaOficioSolicitud(new Date());
		anuenciaPreview.setNumeroOficioRespuestaAnuencia("xxxx-xxxxx-xxxx");
		anuenciaPreview.setNumeroOficioSolicitud("xxxx-xxxx");
		anuenciaPreview.setNumeroAutorizacionAnuencia("xxx-xxxx-xxx");
		anuenciaPreview.setEstatusAnuencia(estatus);
		anuenciaPreview.setNumeroSolicitudRequisicion("xxx-xxx-xxx");
		anuenciaPreview.setAutorizacionPresupuesto(Boolean.TRUE);
		anuenciaPreview.setNumeroRequisicion("xxx-xxx");
		anuenciaPreview.setId(0L);
		anuenciaPreview.setCatalogoAreaAdministrativa(admin);
		anuenciaPreview.setUsuarioSolicitante(usuario);
		anuenciaPreview.setTelefonoOficioSolicitud("000-111-1111");
		anuenciaPreview.setUsuarioEncabezadoSolicitud("XXX-XXXX-XXXX");
		anuenciaPreview.setUsuarioEncabezadoPuestoSolicitud("XXX-XXXXXXXXXXXXX XXXXX");
		anuenciaPreview.setLeyendaSolicitud("xxxx-xxxx-xxxx-xxxx-xxxxleyenda");
		
		CatalogoUnidadMedida unidad = new CatalogoUnidadMedida();
		unidad.setCodigo("xxxx");
		unidad.setId(0l);
		unidad.setDescripcion("xxxx");
		
		CatalogoPartidas partida =new CatalogoPartidas();
		partida.setCodigo("xxxx");
		partida.setId(0l);
		partida.setNombre("xxxx-xxxx");
		
		CatalogoProyectos proyecto = new CatalogoProyectos();
		proyecto.setCodigo("xxxx-xxxx");
		proyecto.setNombre("xxxx-xxxx");
		proyecto.setId(0L);
		
		CatalogoCategorias categoria = new CatalogoCategorias();
		categoria.setDescripcion("xxxx-xxxxx-xxxxx");
		categoria.setId(0l);
	

		CatalogoSubCategorias subcategoria = new CatalogoSubCategorias();
		subcategoria.setId(0l);
		subcategoria.setDescripcion("xxx-xxx-xxx");
		
		AnuenciaLote lote = new AnuenciaLote();
		lote.setDescripcionLote("xxx-xxx-xxx-xxx-xxx");
		lote.setDescripcionLoteAbrev("xxx-xxx-xxx-xxx-xxx");
		lote.setActivo(Boolean.TRUE);
		lote.setAnuencia(anuenciaPreview);
		lote.setNumeroLote(1L);
		lote.setCantidad(1L);
		lote.setUnidadMedida(unidad);
		lote.setPartida(partida);
		lote.setProyecto(proyecto);
		lote.setMonto(BigDecimal.ZERO);
		lote.setCantidad(0l);
		lote.setPrecioUnitario(BigDecimal.ZERO);
		lote.setPrecioFinal(BigDecimal.ZERO);
		lote.setCategoria(categoria);
		lote.setSubCategoria(subcategoria);
		
		Set<AnuenciaLote> lotes = new HashSet<AnuenciaLote>();
		lotes.add(lote);
		 
		anuenciaPreview.setLotes(lotes);
		
		return anuenciaPreview;
		
	}
}
