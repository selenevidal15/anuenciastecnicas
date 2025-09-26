package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloAgrupacionDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.model.ModuloAgrupacion;

public interface ModuloAgrupadorMapper {
	
	ModuloAgrupacionDetalleDto mapModuloAgrupador(ModuloAgrupacion moduloAgrupacion);
	
	List<ModuloAgrupacionDetalleDto> mapModuloAgrupacionDetalle (Collection<ModuloAgrupacion> moduloAgrupaciones);
}
