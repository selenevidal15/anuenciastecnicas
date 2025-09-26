package mx.gob.tabasco.sa.anuencia.service;

import java.util.List;

import mx.gob.tabasco.sa.anuencia.data.dto.AnuenciaLoteDto;
import mx.gob.tabasco.sa.anuencia.data.model.Anuencia;
import mx.gob.tabasco.sa.anuencia.data.model.AnuenciaLote;
import mx.gob.tabasco.sa.anuencia.data.model.PlantillaDictamenVistoBueno;

public interface AnuenciaLoteService {
	AnuenciaLoteDto getById(long id);
	
	AnuenciaLoteDto guardar(AnuenciaLoteDto anuenciaLoteDto);

	AnuenciaLoteDto actualizar(long id_anuencia_lote, AnuenciaLoteDto anuenciaLoteDto);
	
	void eliminar(long id_anuencia_lote);

	List<AnuenciaLoteDto> getByAnuencia(long id_anuencia);
	
	public List<AnuenciaLoteDto> getLotesByIdAnuencia(long id_anuencia);

	boolean move(long idAnuencia, long idLote, String direccion);

	boolean moveTo(long idAnuencia, long idLote, long numeroHasta, String direccion);
	
	public void recalculoTotalAnuencia(Long idAnuencia, AnuenciaLote anuenciaLoteSave, AnuenciaLote anuenciaLoteDelete);
	
	boolean validarDocLote(long id);
	
	boolean validarConCopia(String usuario);
	
	public String getDictamenPlantillaCompraContratacion(Anuencia anuencia);
}
