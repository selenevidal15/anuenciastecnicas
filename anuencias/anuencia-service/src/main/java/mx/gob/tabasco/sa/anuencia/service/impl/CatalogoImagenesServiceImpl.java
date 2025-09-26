package mx.gob.tabasco.sa.anuencia.service.impl;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoImagenes;
import mx.gob.tabasco.sa.anuencia.data.repository.CatalogoImagenesRepository;
import mx.gob.tabasco.sa.anuencia.mapper.impl.CatalogoImagenesMapperImpl;
import mx.gob.tabasco.sa.anuencia.service.CatalogoImagenesService;

@Service("catalogoImagenesServiceImpl")
@Transactional(readOnly = true)
public class CatalogoImagenesServiceImpl implements CatalogoImagenesService {
	
	private CatalogoImagenesMapperImpl catalogoImagenesMapperImpl = new CatalogoImagenesMapperImpl();

	@Autowired
	private CatalogoImagenesRepository catalogoImagenesRepository;

	@Override
	@Transactional
	public CatalogoImagenesDto guardar(CatalogoImagenesDto catalogoImagenesDto) {
		
		CatalogoImagenes catalogoImagenes = catalogoImagenesMapperImpl.populateCatalogoImagenes(catalogoImagenesDto);
		
		catalogoImagenesRepository.save(catalogoImagenes);

		CatalogoImagenesDto catalogoImagenesDtoResult = catalogoImagenesMapperImpl.mapCatalogoImagenes(catalogoImagenes);

		return catalogoImagenesDtoResult;
	}
	
	/*
	 * Método para eliminar la imagen del documento
	 */
	@Override
	@Transactional
	public CatalogoImagenesDto actualizar(Long id_CatImagen, CatalogoImagenesDto catalogoImagenesDto) {
		Optional<CatalogoImagenes> catalogoImagen = catalogoImagenesRepository.findById(id_CatImagen);

		if (!catalogoImagen.isPresent()) {
			throw new RuntimeException("La Imagen con id :" + " " + id_CatImagen + " " + "no existe");
		}

		CatalogoImagenes catImagenUpdate = catalogoImagenesRepository.save(catalogoImagenesMapperImpl.populateCatalogoImagenes(catalogoImagenesDto));

		return catalogoImagenesMapperImpl.mapCatalogoImagenes(catImagenUpdate);
	}
	
	/*
	 * Método para eliminar la imagen del documento
	 */
	@Override
	@Transactional(readOnly = false)
	public void eliminar(Long idCatalogoImagenes) {

		Optional<CatalogoImagenes> catalogoImagenes= catalogoImagenesRepository.findById(idCatalogoImagenes);

		if (!catalogoImagenes.isPresent()) {
			throw new RuntimeException("No se ncontro la imagen" + " " + idCatalogoImagenes);
		}

		try {
			catalogoImagenesRepository.delete(catalogoImagenes.get());
		} catch (Exception e) {
			throw new RuntimeException("La imagen no se elimino correctamente.");
		}
	}
		
	@Override
	@Transactional
	public CatalogoImagenesDto guardarImagen(MultipartFile imagen, String modulo, String catalogoImagenesDto) throws Exception{
		
		// Declaracion de variables
		CatalogoImagenesDto catalogoImagenesDtoSave = new CatalogoImagenesDto();
		String descripcionImagen = null;
		String rutaFisica = null;
		String extension = null;
		int lastIndexOf = 0;
		
		Calendar fecha = Calendar.getInstance();
		Integer miliSegundo = fecha.get(Calendar.MILLISECOND);
		Integer segundo = fecha.get(Calendar.SECOND);
		Integer minuto = fecha.get(Calendar.MINUTE);
		
		CatalogoImagenesDto catalogoImagen = null;
		
		if(catalogoImagenesDto != null) {
			catalogoImagen = new ObjectMapper().readValue(catalogoImagenesDto,CatalogoImagenesDto.class);
		}

		// Se crea la variable para la rura fisica a guardar
		rutaFisica = AnuenciaHome.pathCatalogoImagen + AnuenciaHome.separator + modulo + AnuenciaHome.separator;

		// Se crea la ruta en el directorio
		File directorio = new File(rutaFisica);
		if (!directorio.exists()) {
			if (directorio.mkdirs()) {
				System.out.println("El directorio fue creado.");
			} else {
				System.out.println("Error al crear el directorio");
			}
		}

		if (imagen != null && !imagen.isEmpty()) {
			// Calcula el tamaï¿½o de la extension
			lastIndexOf = imagen.getOriginalFilename().lastIndexOf(".");

			// Se obtiene la extension
			extension = imagen.getOriginalFilename().substring(lastIndexOf);
			
			descripcionImagen = "" + minuto + segundo + miliSegundo + catalogoImagen.getNombre() + extension;
			
			// ruta del archivo
			Path rutaArchivo = Paths.get(rutaFisica).resolve(descripcionImagen).toAbsolutePath();

			try {

				Files.copy(imagen.getInputStream(), rutaArchivo);

			} catch (IOException e) {
				throw new RuntimeException("Error al subir la imagen");
				
			}
			
			catalogoImagenesDtoSave.setNombre(catalogoImagen.getNombre());
			catalogoImagenesDtoSave.setDescripcion(descripcionImagen);
			catalogoImagenesDtoSave.setRuta(directorio.getAbsolutePath());
			
			return this.guardar(catalogoImagenesDtoSave);
 
		} 

		 throw new RuntimeException("La imagen no puede ser null");
	}
	
	@Override
	@Transactional
	public CatalogoImagenesDto actualizarImagen(MultipartFile imagen,  String catalogoImagenesDtoR, boolean isEntidad) throws Exception {
		
		// Declaracion de variables
		CatalogoImagenesDto catalogoImagenesDtoSave = new CatalogoImagenesDto();
		String descripcionImagen = null;
		String rutaFisica = null;
		CatalogoImagenesDto catalogoImagenesDto = null;
		String extension = null;
		int lastIndexOf = 0;
		
		Calendar fecha = Calendar.getInstance();
		Integer miliSegundo = fecha.get(Calendar.MILLISECOND);
		Integer segundo = fecha.get(Calendar.SECOND);
		Integer minuto = fecha.get(Calendar.MINUTE);
		
		if(catalogoImagenesDtoR != null) {
			catalogoImagenesDto =new ObjectMapper().readValue(catalogoImagenesDtoR,CatalogoImagenesDto.class);
		}
		
		//se elimina la imagen anterior
		Optional<CatalogoImagenes> catalogoImagenes = catalogoImagenesRepository.findById(catalogoImagenesDto.getId());
		
		if (!catalogoImagenes.isPresent()) {
			throw new RuntimeException("No se obtuvo la imagen.");
		}

		// Se crea la variable para la rura fisica a guardar
		rutaFisica = catalogoImagenes.get().getRuta();

		// Se crea la ruta en el directorio
		File directorio = new File(rutaFisica);
		if (!directorio.exists()) {
			if (directorio.mkdirs()) {
				System.out.println("El directorio fue creado.");
			} else {
				System.out.println("Error al crear el directorio");
			}
		}

		if (imagen != null && !imagen.isEmpty()) {
			// Calcula el tamaï¿½o de la extension
			lastIndexOf = imagen.getOriginalFilename().lastIndexOf(".");

			// Se obtiene la extension
			extension = imagen.getOriginalFilename().substring(lastIndexOf);
						
			descripcionImagen = "" + minuto + segundo + miliSegundo + catalogoImagenesDto.getNombre() + extension;

			// ruta del archivo
			Path rutaArchivo = Paths.get(rutaFisica).resolve(descripcionImagen).toAbsolutePath();

			try {
				
				if (catalogoImagenes != null && !isEntidad) {

					String nombreArchivoDelete = catalogoImagenes.get().getDescripcion();

					if (nombreArchivoDelete != null && nombreArchivoDelete.length() > 0) {
						Path rutaArchivoDelete = Paths.get(catalogoImagenes.get().getRuta()).resolve(nombreArchivoDelete).toAbsolutePath();
						File archivo = rutaArchivoDelete.toFile();
						if (archivo.exists() && archivo.canRead()) {
							archivo.delete();
						}
					}
				}

				Files.copy(imagen.getInputStream(), rutaArchivo);

			} catch (IOException e) {
				throw new RuntimeException("Error al subir la imagen");
			}

			catalogoImagenesDtoSave.setId(catalogoImagenes.get().getId());
			catalogoImagenesDtoSave.setNombre(catalogoImagenesDto.getNombre());
			catalogoImagenesDtoSave.setDescripcion(descripcionImagen);
			catalogoImagenesDtoSave.setRuta(directorio.getAbsolutePath());

			return this.actualizar(catalogoImagenesDto.getId(), catalogoImagenesDtoSave);
		} else {
			catalogoImagenesDtoSave.setId(catalogoImagenes.get().getId());
			catalogoImagenesDtoSave.setNombre(catalogoImagenesDto.getNombre());
			catalogoImagenesDtoSave.setDescripcion(catalogoImagenes.get().getDescripcion());
			catalogoImagenesDtoSave.setRuta(catalogoImagenes.get().getRuta());

			return this.actualizar(catalogoImagenesDto.getId(), catalogoImagenesDtoSave);
		}

	}
	
	@Override
	@Transactional
	public void eliminarImagen(@PathVariable("id_CatImagen") Long id_CatImagen) {

		Optional<CatalogoImagenes> catalogoImagenes = catalogoImagenesRepository.findById(id_CatImagen);
		
		if (!catalogoImagenes.isPresent()) {
			throw new RuntimeException("No se obtuvo la imagen.");
		}
		
		this.eliminar(catalogoImagenes.get().getId());
		
		if (catalogoImagenes != null) {

			String nombreArchivoDelete = catalogoImagenes.get().getDescripcion();

			if (nombreArchivoDelete != null && nombreArchivoDelete.length() > 0) {
				Path rutaArchivoDelete = Paths.get(catalogoImagenes.get().getRuta()).resolve(nombreArchivoDelete).toAbsolutePath();
				File archivo = rutaArchivoDelete.toFile();
				if (archivo.exists() && archivo.canRead()) {
					archivo.delete();
				}
			}
		}
	
	}
	
	@Override
	@Transactional
	public void eliminarImagenAdmin(@PathVariable("id_CatImagen") Long id_CatImagen) {

		Optional<CatalogoImagenes> catalogoImagenes = catalogoImagenesRepository.findById(id_CatImagen);
		
		if (!catalogoImagenes.isPresent()) {
			throw new RuntimeException("No se obtuvo la imagen.");
		}
		
		this.eliminar(catalogoImagenes.get().getId());
	
	}
	
	/**
	 * Método que devuleve la lista de todas las imagenes del catálogo
	 */
	@Override
	public List<CatalogoImagenesDto> listCatalogoImagenes() {
		List<CatalogoImagenes> listCatalogoImagenes = catalogoImagenesRepository.findAll();


		return catalogoImagenesMapperImpl.mapListCatalogoImagenes(listCatalogoImagenes);
	}
	
	
	/**	
	 * Método par visualizar imagenes
	 */
	@Override
	public CatalogoImagenesDto getCatalogoImagenesById(Long idImagen) {

		Optional<CatalogoImagenes> catalogoImagenesConsulta = catalogoImagenesRepository
				.findById(idImagen);

		if (!catalogoImagenesConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la imagen..");
		}

		return catalogoImagenesMapperImpl.mapCatalogoImagenes(catalogoImagenesConsulta.get());
	}
	
	@Override
	public ResponseEntity<Resource> verCatalogoImagenesById(Long idImagen) {

		Optional<CatalogoImagenes> catalogoImagenesConsulta = catalogoImagenesRepository
				.findById(idImagen);

		if (!catalogoImagenesConsulta.isPresent()) {
			throw new RuntimeException("No se obtuvo la imagen..");
		}

		Resource recurso = null;
		
		Path rutaArchivo = Paths.get(catalogoImagenesConsulta.get().getRuta() + AnuenciaHome.separator)
				.resolve(catalogoImagenesConsulta.get().getDescripcion()).toAbsolutePath();
		
		try {
			recurso = new UrlResource(rutaArchivo.toUri());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		if(recurso.exists() && !recurso.isReadable()) {
			throw new RuntimeException("Error no se pudo cargar l archivo");
		}else {
			HttpHeaders cabecera = new HttpHeaders();
			cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");
			
			return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
		}
	}
	
}
