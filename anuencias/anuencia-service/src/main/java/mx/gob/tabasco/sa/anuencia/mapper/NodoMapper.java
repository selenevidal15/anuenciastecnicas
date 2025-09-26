package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Set;

import mx.gob.tabasco.sa.anuencia.data.dto.NodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.Nodo;

public interface NodoMapper {
	Set<NodoDto> mapNodos(Set<Nodo> nodos);

	NodoDto mapNodo(Nodo nodo);
}
