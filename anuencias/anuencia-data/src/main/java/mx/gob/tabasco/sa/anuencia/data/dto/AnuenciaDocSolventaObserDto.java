package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaDocSolventaObserDto {
	AnuenciaDocumentoDto documento;
	AnuenciaObservacionDto observacion;
	Boolean aplico;
}
