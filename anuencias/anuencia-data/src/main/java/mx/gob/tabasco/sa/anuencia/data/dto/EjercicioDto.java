package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class EjercicioDto {
	private Long id;
	private String descripcion;
	private Boolean activo;
}
