package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaLoteSolventaObservacionDto{
	private AnuenciaLoteDto lote;
	private AnuenciaObservacionDto observacion;
}
