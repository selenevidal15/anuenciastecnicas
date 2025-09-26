package mx.gob.tabasco.sa.anuencia.data.dto;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaqueteModuloObservacionDto {
	AnuenciaObservacionPaqueteDto paquete;
	
	List<ObservacionDto> listaAnuencia;
	List<ObservacionDto> listaLote;
	List<ObservacionDto> listaAnuenciaDocumento;
	List<ObservacionDto> listaSubCatDocumento;
}
