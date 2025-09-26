package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.EntidadFederativaDto;
import mx.gob.tabasco.sa.anuencia.data.model.EntidadFederativa;

public interface EntidadFederativaMapper {
	
	EntidadFederativaDto mapEntidadFederativa(EntidadFederativa entidadFederativa);
	
	List<EntidadFederativaDto> mapEntidadesFederativas(List<EntidadFederativa> listaEntidadesFederativas);
}
