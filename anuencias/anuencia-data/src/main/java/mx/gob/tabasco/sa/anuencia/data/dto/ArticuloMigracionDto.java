package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ArticuloMigracionDto {
	
	private String codigoArticulo;
	private String nombreArticulo;
	private String codigoPartida;
	private String codUnidadMedida;

}
