package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.TablaColumnaDto;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;
import mx.gob.tabasco.sa.anuencia.mapper.TablaColumnaMapper;

@Component
public class TablaColumnaMapperImpl implements TablaColumnaMapper{

	@Override
	public TablaColumnaDto mapTablaColumna(TablaColumna tablaColumna) {
		TablaColumnaDto tablaColumnaDto = new TablaColumnaDto();
		BeanUtils.copyProperties(tablaColumna, tablaColumnaDto);
		
		return tablaColumnaDto;
	}

	@Override
	public List<TablaColumnaDto> mapTablaColumnas(Collection<TablaColumna> listaTablaColumna) {
		
		List<TablaColumnaDto> listaTablaEtiquetaDto = new ArrayList<TablaColumnaDto>();

		listaTablaEtiquetaDto.addAll(listaTablaColumna.stream().map(tablaColumna -> {
			TablaColumnaDto tablaColumnaDto = this.mapTablaColumna(tablaColumna);

			return tablaColumnaDto;
		}).collect(Collectors.toList()));

		return listaTablaEtiquetaDto;
	}

}
