package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.MunicipioDto;
import mx.gob.tabasco.sa.anuencia.data.model.Municipio;

public interface MunicipioMapper {
	
	MunicipioDto mapMunicipio(Municipio municipio);
	
	List<MunicipioDto> mapListaMunicipios(List<Municipio> listaMunicipios);
}
