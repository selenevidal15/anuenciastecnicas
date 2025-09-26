package mx.gob.tabasco.sa.anuencia.mapper.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.CatalogoCabmiDto;
import mx.gob.tabasco.sa.anuencia.data.model.CatalogoCabmis;
import mx.gob.tabasco.sa.anuencia.mapper.CabmiMapper;

@Component
public class CabmiMapperImpl implements CabmiMapper{
	
	@Override
	public CatalogoCabmiDto mapCabmi(CatalogoCabmis cabmi) {
		CatalogoCabmiDto cabmiDto = new CatalogoCabmiDto();
		BeanUtils.copyProperties(cabmi, cabmiDto);
		/*if (cabmi.getPartida() != null) {
			cabmiDto.setIdPartida(cabmi.getPartida().getId());
		}*/
		/*if (cabmi.getUnidadMedida() != null) {
			cabmiDto.setIdUnidadMedida(cabmi.getUnidadMedida().getId());
		}*/
		return cabmiDto;
	}

}
