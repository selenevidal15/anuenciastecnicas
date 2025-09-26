package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class PartidaDto {
	private Long id;
	private String codigo;
	private String nombre;
	private Long ejercicio;
	private String formatoSalida;
}
