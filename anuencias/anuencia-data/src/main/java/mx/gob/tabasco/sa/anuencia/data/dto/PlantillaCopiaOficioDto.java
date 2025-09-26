package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlantillaCopiaOficioDto {
	private Long id;
	private UserDto usuario;
	private Long idAnuencia;
	private Long orden;
	private String tipo;
}
