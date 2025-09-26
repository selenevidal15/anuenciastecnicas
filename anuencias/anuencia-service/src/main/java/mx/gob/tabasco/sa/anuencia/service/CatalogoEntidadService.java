package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoEntidadesDto;

public interface CatalogoEntidadService {
	
	CatalogoEntidadesDto guardar(CatalogoEntidadesDto catalogoEntidadesDto);
	
	CatalogoEntidadesDto actualizar(CatalogoEntidadesDto catalogoEntidadesDto,Long id);
	
	CatalogoEntidadesDto eliminar(Long id);
	
	CatalogoEntidadesDto getById(Long id);
	
	CatalogoEntidadesDto cambiarEstado(Long id, Boolean estado);
	
	List<CatalogoEntidadesDto> list();
	
	List<CatalogoEntidadesDto> listAll();
	
	CatalogoEntidadesDto eliminarImagen(Long id);

}
