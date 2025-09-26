package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.DominioValidoDto;
import mx.gob.tabasco.sa.anuencia.data.model.DominioValido;

@Component
public class DominioValidoMapperImpl {
	
	public DominioValidoDto mapDominioValido(DominioValido dominioValido) {
		DominioValidoDto dominioValidoDto = new DominioValidoDto(); 
		BeanUtils.copyProperties(dominioValido,dominioValidoDto);
		return dominioValidoDto;
	}
	

	public List<DominioValidoDto> mapListaDominioValido(List<DominioValido> dominioValido){
		List<DominioValidoDto> lista = new ArrayList<DominioValidoDto>();
		
		lista.addAll(dominioValido.stream().map(dominiosValido -> {
			return this.mapDominioValido(dominiosValido);
		}).collect(Collectors.toList()));
		
		return lista;
	} 
}
