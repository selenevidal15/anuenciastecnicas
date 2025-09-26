package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlantillaOficioRespuestaConCopiaDto {
	private Long id;
	private String titulo;
	private String nombreCompleto;
	private String cargo;
	private Integer orden;
	private Long idPlantillaOficio;
	private Long idPlantillaSolicitud;

}
