package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;
import mx.gob.tabasco.sa.anuencia.data.dto.MunicipioDto;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;
import mx.gob.tabasco.sa.anuencia.mapper.MunicipioMapper;

@Component
public class MunicipioMapperImpl implements MunicipioMapper {

	@Autowired
	EntidadFederativaMapperImpl entidadFederativaMapperImpl = new EntidadFederativaMapperImpl();
	
	@Override
	public MunicipioDto mapMunicipio(Municipio municipio) {
		MunicipioDto municipioDto = new MunicipioDto();
		
		BeanUtils.copyProperties(municipio, municipioDto);
		
		EntidadFederativaDto entidadFederativaDto = entidadFederativaMapperImpl.mapEntidadFederativa(municipio.getEntidadFederativa());
		
		municipioDto.setEntidadFederativaDto(entidadFederativaDto);
		
		return municipioDto;
	}

	@Override
	public List<MunicipioDto> mapListaMunicipios(List<Municipio> listaMunicipios) {
		List<MunicipioDto> listaMunicipiosDto = new ArrayList<MunicipioDto>();
		
		listaMunicipiosDto.addAll(listaMunicipios.stream().map(municipio -> {
			return this.mapMunicipio(municipio);
		}).collect(Collectors.toList()));
		
		return listaMunicipiosDto;
	}

}
