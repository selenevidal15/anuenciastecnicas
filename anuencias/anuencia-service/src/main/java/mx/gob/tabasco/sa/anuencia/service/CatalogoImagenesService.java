package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoImagenesDto;

public interface CatalogoImagenesService {
	
	CatalogoImagenesDto guardarImagen(MultipartFile imagen, String modulo, String catalogoImagenesDto)throws Exception;

	CatalogoImagenesDto guardar(CatalogoImagenesDto catalogoImagenesDto);
	
	CatalogoImagenesDto actualizar(Long id_CatImagen, CatalogoImagenesDto catalogoImagenesDto);
	
	void eliminar(Long idCatalogoImagenes);
	
	void eliminarImagen(@PathVariable("id_CatImagen") Long id_CatImagen);
	
	CatalogoImagenesDto actualizarImagen(MultipartFile imagen, String catalogoImagenesDto, boolean isEntidad)throws Exception;
	
	List<CatalogoImagenesDto> listCatalogoImagenes();
	
	ResponseEntity<Resource> verCatalogoImagenesById(Long idImagen) ;
	
	CatalogoImagenesDto getCatalogoImagenesById(Long idImagen) ;
	
	void eliminarImagenAdmin(@PathVariable("id_CatImagen") Long id_CatImagen);
}
