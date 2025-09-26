package mx.gob.tabasco.sa.anuencia.service.impl;

public class AnuenciaHome {
	public static final String ANUENCIA_HOME = "Home";
	/** Simbolo del separador de archivos del sistema operativo donde se encuentre la aplicacion. */
	public static final String separator = System.getProperty("file.separator");
	public static final String PNG = ".png";
	public static final String JPG = ".jpg";
	
	/**Ruta del jasper anuencia*/
	public static final String VISTOBUENOJASPER = "anuencia.jasper";
	
	/**Ruta del jasper anuencia dictamen*/
	public static final String DICTAMENJASPER = "anuenciaDictamen.jasper";
	
	/**Ruta del jasper oficio visto bueno*/
	public static final String OFICIOVBJASPER = "oficioVistoBueno.jasper";
	
	/**Ruta del jasper oficio visto bueno*/
	public static final String OFICIOVBENAUSENCIAJASPER = "oficioVistoBuenoEnAusencia.jasper";
	
	/**Ruta del jasper oficio dictamen*/
	public static final String OFICIODICTAMENJASPER = "oficioDictamenTecnico.jasper";
	
	/**Ruta del jasper oficio dictamen*/
	public static final String OFICIODICTAMENENAUSENCIAJASPER = "oficioDictamenTecnicoEnAusencia.jasper";
	
	/**Ruta del jasper solicitud dictamen*/
	public static final String SOLICITUDDICTAMENJASPER = "solicitudDictamen.jasper";
			
	/**Ruta del jasper anuencia*/
	public static final String SOLICITUDVISTOBUENOJASPER = "solicitudVistoBueno.jasper";
		
	/** Ruta raiz del home de la aplicación para obtener los reportes */
	public static final String pathReporte = ANUENCIA_HOME + separator + "reportes" + separator;
	
	/**Raiz ruta para obtener documentos de anuencias.*/
	public static final String pathImagen = ANUENCIA_HOME + separator + "imagenes" + separator + "Entidad" + separator;
	
	public static final String pathCatalogoImagen = ANUENCIA_HOME + separator + "imagenes" + separator;
	
	/**Raiz ruta para obtener documentos de anuencias.*/
	public static final String pathFileDocumentos = ANUENCIA_HOME + separator + "documentos" + separator;
	
	/**Raiz ruta para archivo de carga masiva */
	public static final String pathFileCargaMasiva = ANUENCIA_HOME + separator + "carga_masiva" + separator;
	
	/**Raiz ruta para obtener las imagenes del los modulos del sistema.*/
	public static final String pathFileImagenes = ANUENCIA_HOME + separator + "imagenes" + separator;
	
	/**Raiz ruta para obtener documentos de anuencias.*/
	public static final String pathLogosDependencia = ANUENCIA_HOME + separator + "imagenes"+separator+"Entidad"+separator;
	
	/**PackageModel*/
	public static final String packageModel = "mx.gob.tabasco.sa.anuencia.data.model.";
	public static final String FONDO_REPORTE = "backGroudReportes.jpg";
	public static final String MARCA_AGUA_PRE = "MarcaPreVisualizacion.png";
	public static final String IMAGENPREVIEW = "LogoEstado.jpg";
}
