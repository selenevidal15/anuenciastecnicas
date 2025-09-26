package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Set;

import mx.gob.tabasco.sa.anuencia.data.dto.ProcesoNodoDto;
import mx.gob.tabasco.sa.anuencia.data.model.ProcesoNodo;

public interface ProcesoNodoMapper {
	Set<ProcesoNodoDto> mapProcesoNodos(Set<ProcesoNodo> procesoNodos);

	ProcesoNodoDto mapProcesoNodo(ProcesoNodo procesoNodo);
}
