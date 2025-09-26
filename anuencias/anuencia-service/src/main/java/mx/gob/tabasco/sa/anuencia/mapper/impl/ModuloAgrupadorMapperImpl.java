package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloAgrupacionDetalleDto;
import mx.gob.tabasco.sa.anuencia.data.model.ModuloAgrupacion;

public class ModuloAgrupadorMapperImpl {
	
	@Autowired
	ModuloMapperImpl moduloMapperImpl = new ModuloMapperImpl();
	
	@Autowired
	public ModuloAgrupacionDetalleDto mapModuloAgrupador(ModuloAgrupacion moduloAgrupacion) {
		ModuloAgrupacionDetalleDto moduloAgrupacionDetalleDto = new ModuloAgrupacionDetalleDto();
		
		BeanUtils.copyProperties(moduloAgrupacion, moduloAgrupacionDetalleDto);
		
		if(moduloAgrupacion.getModulos().size() > 0 ) {
			moduloAgrupacionDetalleDto.setListaModulo(moduloMapperImpl.mapModulos(moduloAgrupacion.getModulos()));
		}
		
		return moduloAgrupacionDetalleDto;
	}
	
	@Autowired
	public List<ModuloAgrupacionDetalleDto> mapModuloAgrupadorList(List<ModuloAgrupacion> moduloAgrupacionlist){
		List<ModuloAgrupacionDetalleDto> moduloAgrupacionDetalleDtos = new ArrayList<ModuloAgrupacionDetalleDto>();
		
		if(moduloAgrupacionlist.size() > 0) {
			moduloAgrupacionlist.forEach(modAgrupador ->{
				moduloAgrupacionDetalleDtos.add(this.mapModuloAgrupador(modAgrupador));
			});
		}
			
		return moduloAgrupacionDetalleDtos;
	}
}
