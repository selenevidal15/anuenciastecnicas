package mx.gob.tabasco.sa.anuencia.mapper.impl;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import mx.gob.tabasco.sa.anuencia.data.dto.NodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Nodo;
import mx.gob.tabasco.sa.anuencia.mapper.NodoMapper;

@Component
public class NodoMapperImpl implements NodoMapper {

	@Override
	public Set<NodoDto> mapNodos(Set<Nodo> nodos) {
		Set<NodoDto> nodoDtos = new HashSet<>();

		// TODO Auto-generated method stub
		nodoDtos.addAll(nodos.stream().map(nodo -> {
			return this.mapNodo(nodo);
		}).collect(Collectors.toSet()));

		return nodoDtos;
	}

	@Override
	public NodoDto mapNodo(Nodo nodo) {
		// TODO Auto-generated method stub
		NodoDto nodoDto = new NodoDto();

		BeanUtils.copyProperties(nodo, nodoDto);

		nodoDto.setCodigoFlujo(nodo.getFlujo().getCodigo());
		nodoDto.setCodigoNodoTipo(nodo.getNodoTipo().getCodigo());

		return nodoDto;
	}

}
