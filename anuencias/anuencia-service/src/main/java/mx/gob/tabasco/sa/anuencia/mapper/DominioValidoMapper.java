package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.DominioValidoDto;
import mx.gob.tabasco.sa.anuencia.data.model.DominioValido;

public interface DominioValidoMapper {
	DominioValidoDto mapDominioValido(DominioValido dominioValido);
	
	List<DominioValidoDto> mapListaDominioValido(List<DominioValido> dominioValido);
	
}
