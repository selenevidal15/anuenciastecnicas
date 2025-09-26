package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ValidadorDto;
import mx.gob.tabasco.sa.anuencia.data.model.Validador;

public interface ValidadorMapper {

	List<ValidadorDto> mapValidadores(Collection<Validador> listaConsulta);
}
