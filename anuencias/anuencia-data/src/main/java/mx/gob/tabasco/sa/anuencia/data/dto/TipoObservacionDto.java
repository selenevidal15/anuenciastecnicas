package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TipoObservacionDto {
	private Long id;
	private String codigo;
	private String descripcionTipo;
	private String formatoSalida;
	private boolean activo;
	private boolean editable;	
}
