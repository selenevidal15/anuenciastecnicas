package mx.gob.tabasco.sa.anuencia.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.dto.ArticuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulosMigracion;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoArticulos;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoPartidas;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoUnidadMedida;
import mx.gob.tabasco.sa.anuencia.data.repository.ArticuloMigracionRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoArticuloRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoPartidaRepository;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoUnidadMedidaRepository;
import mx.gob.tabasco.sa.anuencia.mapper.ArticuloMapper;
import mx.gob.tabasco.sa.anuencia.mapper.impl.ArticuloMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoArticuloService;


@Service
public class CatalogoArticuloServiceImpl implements CatalogoArticuloService {
	
	@Autowired
	private CatalogoArticuloRepository catalogoArticuloRepository;
	
	@Autowired
	private ArticuloMigracionRepository articuloMigracionRepository;
	
	@Autowired
	CatalogoPartidaRepository partidaRepository;
	
	@Autowired
	CatalogoUnidadMedidaRepository unidadMedidaRepository; 
	
	@Autowired
	ArticuloMapper articuloMapper; 
	
	@Autowired
	ArticuloMapperImpl articuloMapperImpl;
	
	
	@Override
	@Transactional(readOnly = false)
	public ArticuloDto getById(Long id){
		Optional <CatalogoArticulos> articulo = catalogoArticuloRepository.findById(id);
		if (!articulo.isPresent()) {
			throw new RuntimeException("El Articulo con id :" + " " + id + " " + "no existe");
		}
		return articuloMapperImpl.mapArticulo(articulo.get());
		//return null;
	}
	
	
	@Override
	public List<ArticuloDto> listAll() {
		// TODO Auto-generated method stub
		List<ArticuloDto> listaResponse = new ArrayList<ArticuloDto>();

		List<CatalogoArticulos> listaConsulta = catalogoArticuloRepository.findAll();

		if (!listaConsulta.isEmpty()) {
			listaResponse.addAll(articuloMapperImpl.mapArticulos(listaConsulta));
		}

		return listaResponse;
	}

	
	@Override
	public List<ArticuloDto> listByPartida(Long idPartida) {
		// TODO Auto-generated method stub
		List<ArticuloDto> listaResponse = new ArrayList<>();
		Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findById(idPartida);
		
		if(!partidaConsulta.isPresent()) {
			throw new RuntimeException("No se encontró la partida -> " + idPartida);
		}
		
		List<CatalogoArticulos> listaConsulta = catalogoArticuloRepository.findByPartidaAndActivo(partidaConsulta.get(), true);
		
		if(!listaConsulta.isEmpty() ) {
			listaResponse.addAll(articuloMapperImpl.mapArticulos(listaConsulta));
		}
		
		return listaResponse;
	}
	
	
	@Override
	public List<ArticuloDto> listByPartidaAndEbsOracle(Long idPartida, String ebsOracle) {
		// TODO Auto-generated method stub
		List<ArticuloDto> listaResponse = new ArrayList<>();
		Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findById(idPartida);
		
		if(!partidaConsulta.isPresent()) {
			throw new RuntimeException("No se encontró la partida -> " + idPartida);
		}
				
		List<CatalogoArticulos> listaConsulta = catalogoArticuloRepository.findByPartidaAndEbsOracleOrEbsOracleAndActivo(partidaConsulta.get(), ebsOracle);
		
		if(!listaConsulta.isEmpty() ) {
			listaResponse.addAll(articuloMapperImpl.mapArticulos(listaConsulta));
		}
		
		return listaResponse;
	}

	
	@Override
	@Transactional
	public ArticuloDto cambiarEstado(Long id, Boolean estado) {

		Optional<CatalogoArticulos> catalogoArticulos = catalogoArticuloRepository.findById(id);

		if (estado) {
			catalogoArticulos.get().setActivo(Boolean.TRUE);
		} else {
			catalogoArticulos.get().setActivo(Boolean.FALSE);
		}

		catalogoArticuloRepository.save(catalogoArticulos.get());

		return articuloMapperImpl.mapArticulo(catalogoArticulos.get());
	}
	
	@Override
	@Transactional(readOnly = false)
	public ArticuloDto guardar(ArticuloDto articulo) {
		CatalogoArticulos catalogoArt = catalogoArticuloRepository.findByCodigoArticulo(articulo.getCodigoArticulo());
		if (catalogoArt == null) {
			articulo.setActivo(Boolean.TRUE);
			CatalogoArticulos catalogoArtNew = catalogoArticuloRepository.save(this.convertEntity(articulo));
			return this.articuloMapperImpl.mapArticulo(catalogoArtNew);
		}
		else {
			throw new RuntimeException("El Catalogo Articulo con codigo: " + articulo.getCodigoArticulo() + " ya existe");
		}
	}
	
	
	@Override
	@Transactional(readOnly = false)
	public ArticuloDto actualizar(ArticuloDto articulo, Long id){
		Optional<CatalogoArticulos> catalogoArt = catalogoArticuloRepository.findById(id);
		if (!catalogoArt.isPresent()) {
			throw new RuntimeException("El Catalogo Articulo con id: " + id + " no existe");
		}
		CatalogoArticulos catalogoArtObj = catalogoArticuloRepository.save(this.convertEntity(articulo));
		return this.articuloMapperImpl.mapArticulo(catalogoArtObj);
		
	}
		
	
	@Transactional
	public CatalogoArticulos convertEntity(ArticuloDto articulo){
		Optional<CatalogoPartidas> partida = partidaRepository.findById(articulo.getPartida().getId());
		Optional<CatalogoUnidadMedida> unidadMedida = unidadMedidaRepository.findById(articulo.getUnidadMedida().getId());
		if (!partida.isPresent()){
			throw new RuntimeException("No se encontró la partida: " + articulo.getPartida().getId());
		}
		if(!unidadMedida.isPresent()){
			throw new RuntimeException("No se encontró la unidad de medida: " + articulo.getUnidadMedida().getId());
		}
		return articuloMapperImpl.populateCatalogoArticulos(articulo, partida.get(), unidadMedida.get());
	}
	
	
	@Override
	@Transactional
	public Map<String, Object> guardarArchivo(MultipartFile archivo ) throws Exception {
		 Map<String, Object> response = new HashMap<>();
		 String rutaFisica = null;
		 String nombreArchivoTemporal = null;	
		 String nombreArchivo = null;
		 int lastIndexOf = 0;
		 String extension = null;
			     
	     boolean unidMedidNoexiste = false; 
	     List<CatalogoArticulosMigracion> archivoMigracionError = new ArrayList<CatalogoArticulosMigracion>();
	     
		 Calendar fecha = Calendar.getInstance();
		 Integer segundo = fecha.get(Calendar.SECOND);
			
		 //Se crea la variable para la rura fisica a guardar
		 rutaFisica = AnuenciaHome.pathFileCargaMasiva;

		 // Se crea la ruta en el directorio
		 File directorio = new File(rutaFisica);
		 //System.out.println("directorio raiz:"+ directorio);
		 //System.out.println("rutaFisica:"+rutaFisica);
		 
		 if (!directorio.exists()) {
			if (directorio.mkdirs()) {
				System.out.println("El directorio fue creado.");
			} else {
				System.out.println("Error al crear el directorio");
			}
		 }
				
		 
		 if (archivo != null && !archivo.isEmpty()) {
		     nombreArchivoTemporal = segundo + archivo.getOriginalFilename();
		
			 // Calcula el tamaï¿½o de la extension
			 lastIndexOf = nombreArchivoTemporal.lastIndexOf(".");
		
			 // Se obtiene la extension
			 extension = nombreArchivoTemporal.substring(lastIndexOf);
		
			 // nombre del archivo a guardar en el directorio
			 nombreArchivo = nombreArchivoTemporal.replace(extension, "").replaceAll("[^\\dA-Za-z]", "")
						.replaceAll("[\\W]|_", "").replaceAll("[^a-zA-Z0-9]", "") + extension;
		
			 //System.out.println("nombreArchivoTemporal:"+nombreArchivoTemporal);
			 //System.out.println("nombreArchivo:"+nombreArchivo);
			 
			 File fileCarga = new File(rutaFisica + nombreArchivo);
			 if (fileCarga.exists()){
				 System.out.print("borra archivo");
				 fileCarga.delete();
			 }
			 			 
			 // ruta del archivo			 
			 Path rutaArchivo = Paths.get(rutaFisica).resolve(nombreArchivo).toAbsolutePath();
			 
			 try {			
				Files.copy(archivo.getInputStream(), rutaArchivo);			
				FileInputStream file = new FileInputStream(fileCarga);				
				Workbook wb = null;				
				if (nombreArchivo.matches("^.+\\.(?i)(xls)$")){
					//wb = new XSSFWorkbook(file);
	            	wb = new HSSFWorkbook(file);
				}				
				Sheet sheet = wb.getSheetAt(0);  
	            int rows = sheet.getLastRowNum();	            
	            if(rows==0){
	            	response.put("mensaje", "El archivo esta vacio");
	            	response.put("resultado", "ERROR");	         
	            	return response;
	            }
	            
	            if (sheet.getRow(0).getLastCellNum() != 4) {	            	
	              	response.put("mensaje", "Numero de campos incorrectos en el archivo de carga");
	            	response.put("resultado", "ERROR");	           
	            	return response;
	            }
	            
	            //borrar tabla temporal
	            articuloMigracionRepository.deleteAllInBatch();
	                     
	            for (int i = 1; i <= rows; ++i) {
	            	 Row row = sheet.getRow(i);	      
	                 //System.out.println("s10:"+row.getRowNum());//regresa 6133 renglones
	                                                	        
	                 Cell codArticulo = row.getCell(0);
	                 Cell nomArticulo = row.getCell(1);
	                 Cell organizacion = row.getCell(2);
	                 Cell unidMedida = row.getCell(3);
	                 String codigoArticulo = "";
	                 String nombreArticulo = "";
	                 String codOrganizacion = "";
	                 String unidadMedida = "";
	                 String codigoPartida = "";	                 
	                 	                 	                 
	                 if (row.getCell(0).getCellType() == Cell.CELL_TYPE_STRING) {	                	 
	                	 codigoArticulo = codArticulo.getStringCellValue();
	                 }	                	 
	                 
                     if (row.getCell(0).getCellType() == Cell.CELL_TYPE_NUMERIC) {
                    	 DataFormatter df = new DataFormatter();
                    	 codigoArticulo = df.formatCellValue( codArticulo);
                     }
                     
                     codigoPartida = codigoArticulo.substring(0,5);

                     if (row.getCell(1).getCellType() == Cell.CELL_TYPE_STRING)	                 
	                     nombreArticulo = nomArticulo.getStringCellValue();
                     
                     if (row.getCell(1).getCellType() == Cell.CELL_TYPE_NUMERIC)
                    	 nombreArticulo = "" + nomArticulo.getNumericCellValue();

                     if (row.getCell(2).getCellType() == Cell.CELL_TYPE_STRING) {
                    	 codOrganizacion = organizacion.getStringCellValue();                    	 
                     }	 
                     else if (row.getCell(2).getCellType() == Cell.CELL_TYPE_NUMERIC) {
                    	 codOrganizacion =  String.valueOf( (int)organizacion.getNumericCellValue() );                    	 
                      }       
                    	 
                     if (row.getCell(3).getCellType() == Cell.CELL_TYPE_STRING)
	                     unidadMedida = unidMedida.getStringCellValue();
                     
                     if (row.getCell(3).getCellType() == Cell.CELL_TYPE_NUMERIC)
                    	 unidadMedida = "" + unidMedida.getNumericCellValue();	                    
	                 
	                 CatalogoArticulosMigracion articuloMigracion = new CatalogoArticulosMigracion();
	                 articuloMigracion.setCodigoArticulo(codigoArticulo);
	                 articuloMigracion.setNombreArticulo(nombreArticulo);
	                 articuloMigracion.setOrganizacion(codOrganizacion);
	                 articuloMigracion.setCodigoUnidad(unidadMedida);
	                 articuloMigracion.setCodigoPartida(codigoPartida);
	                 	                 
	                 Optional<CatalogoPartidas> partidaConsulta = partidaRepository.findByCodigo(codigoPartida);
	                 Optional<CatalogoUnidadMedida> unidadMedidaConsulta = unidadMedidaRepository.findByCodigoEbs(unidadMedida);	                                  
	                 
	                 if (partidaConsulta.isPresent()) {	                	 
	                	 articuloMigracion.setCvePartida(partidaConsulta.get().getId());
	                	 if (unidadMedidaConsulta.isPresent()) 
		                	 articuloMigracion.setCveUnidadMedida(unidadMedidaConsulta.get().getId());
		                 else {	 
		                	 articuloMigracion.setMensaje("Unidad de Medida " + unidadMedida + " no existe");
		                	 unidMedidNoexiste = true;
		                	 archivoMigracionError.add(articuloMigracion);
		                 }
	                	 //enviar a base de datos
	                	 cargarTablaTemporal(articuloMigracion);
	                 }
	            }
	            
  	            //desactiva los articulos no cargados
	            catalogoArticuloRepository.desactivateArticulosNotMigrated();
	            
	         }  
			 catch (IOException e) {
					response.put("mensaje", "Error al cargar el archivo");
					response.put("resultado", "ERROR");
					return response;
			 }			 
			 
			 response.put("mensaje", "El Archivo se cargo correctamente");
			 response.put("resultado", "SUCCESS");
			 if (unidMedidNoexiste) {
				 response.put("resultado", "WARNING");
				 response.put("articulosError",archivoMigracionError);
			 }
			 return response;
		  }
		            
		 return response;
		
	}
	
	@Override
	@Transactional(readOnly = false)
	public void cargarTablaTemporal (CatalogoArticulosMigracion articuloMigracion) {		
		CatalogoArticulosMigracion articuloSave = articuloMigracionRepository.save(articuloMigracion);
	}


	
	
	/*
	public void cargarTablaTempora(String sql, String param1, String param2, String param3){
		EntityManager em = getEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.createNativeQuery(sql)
		   .setParameter(1, param1)
		   .setParameter(2, param2)
		   .setParameter(3, param3)
		   .executeUpdate();
		et.commit();
		em.close();		
		
	}

	 @PersistenceContext(unitName = "TEST2PU")
	    private EntityManager em;

	@Override
	public EntityManager getEntityManager() {
        return em;
    }
	*/

}
