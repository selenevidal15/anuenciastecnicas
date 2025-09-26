package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ObservacionDto {
	TablaColumnaDto tablaColumna;
	AnuenciaObservacionDto anuenciaObservacion;
	AnuenciaObservacionPaqueteDto observacionPaquete;
}
