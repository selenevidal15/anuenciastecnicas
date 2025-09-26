package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class TipoAnuenciaDto {
	private Long id;
	
	private String codigo;
	
	private String formatoSalida;

}
