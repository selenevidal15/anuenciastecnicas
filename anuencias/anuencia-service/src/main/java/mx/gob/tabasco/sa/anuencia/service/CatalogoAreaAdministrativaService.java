package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoAreaAdministrativaDto;

public interface CatalogoAreaAdministrativaService {

	CatalogoAreaAdministrativaDto getById(Long id);
	
	CatalogoAreaAdministrativaDto guardar(CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto);
	
	CatalogoAreaAdministrativaDto actualizar(Long id, CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto);
	
	void eliminar(Long id);
	
	List<CatalogoAreaAdministrativaDto> list();
	
	List<CatalogoAreaAdministrativaDto> listAll();
	
	CatalogoAreaAdministrativaDto cambiarEstado(Long id, Boolean estado);
	
	List<CatalogoAreaAdministrativaDto> listCatAreaAdminPorEntidad(Long idEntidad);
	
}
