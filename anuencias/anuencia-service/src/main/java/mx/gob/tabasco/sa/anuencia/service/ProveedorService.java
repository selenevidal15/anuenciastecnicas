package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.CatProveedoresDto;

public interface ProveedorService {
	List<CatProveedoresDto> list();
	List<CatProveedoresDto> search(String textoBuscar);	
	CatProveedoresDto guardar(CatProveedoresDto proveedor);	
	CatProveedoresDto actualizar(CatProveedoresDto proveedor, Long id);
	CatProveedoresDto getById(Long id);
	

}
