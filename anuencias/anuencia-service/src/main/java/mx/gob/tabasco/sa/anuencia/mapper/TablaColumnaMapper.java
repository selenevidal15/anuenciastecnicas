package mx.gob.tabasco.sa.anuencia.mapper;

import java.util.Collection;
import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.TablaColumnaDto;
import mx.gob.tabasco.sa.anuencia.data.model.TablaColumna;

public interface TablaColumnaMapper {

	TablaColumnaDto mapTablaColumna(TablaColumna tablaColumna);

	List<TablaColumnaDto> mapTablaColumnas(Collection<TablaColumna> listaTablaColumna);
}
