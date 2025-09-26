package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.ModuloDto;
import mx.gob.tabasco.sa.anuencia.data.model.Modulo;

public interface ModuloMapper {

	ModuloDto mapModulo(Modulo modulo);

	List<ModuloDto> mapModulos(Collection<Modulo> listaModulos);
}
