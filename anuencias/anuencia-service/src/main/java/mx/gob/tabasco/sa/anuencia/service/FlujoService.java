package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.FlujoDto;
import mx.gob.tabasco.sa.anuencia.data.dto.NodoDto;

public interface FlujoService {
	public FlujoDto getByCodigo(String codigo);

	public FlujoDto getFirstActive();

	List<NodoDto> getEventosCompuerta(Long idCompuerta);
}
