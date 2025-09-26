package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.FlujoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Flujo;
import mx.gob.tabasco.sa.anuencia.mapper.FlujoMapper;

@Component
public class FlujoMapperImpl implements FlujoMapper {
	@Autowired
	NodoMapperImpl nodoMapperImpl = new NodoMapperImpl();

	@Override
	public FlujoDto mapFlujo(Flujo flujo) {
		// TODO Auto-generated method stub
		FlujoDto flujoDto = new FlujoDto();

		BeanUtils.copyProperties(flujo, flujoDto);

		flujoDto.setNodos(flujo.getNodos() != null ? nodoMapperImpl.mapNodos(flujo.getNodos()) : null);

		return flujoDto;
	}

}
