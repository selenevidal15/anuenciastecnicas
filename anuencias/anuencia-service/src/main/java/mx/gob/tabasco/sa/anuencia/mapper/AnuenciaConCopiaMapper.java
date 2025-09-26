package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaConCopiaDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaConCopia;

public interface AnuenciaConCopiaMapper {
	AnuenciaConCopiaDto map(AnuenciaConCopia anuenciaConcopia);

	List<AnuenciaConCopiaDto> mapList(Collection<AnuenciaConCopia> anuenciaConcopiaList);

	AnuenciaConCopia populate(AnuenciaConCopiaDto anuenciaConcopiaDto, Anuencia anuencia);
}
