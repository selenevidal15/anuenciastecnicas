package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntidadFederativaDto {
	private Long id;
	private String codigo;
	private String descripcion;
	private Boolean activo;
}
