package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloDto;

public interface ModuloService {

	List<ModuloDto> obtenerModulos (String codigo_rol);
}
