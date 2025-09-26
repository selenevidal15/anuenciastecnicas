package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class UnidadMedidaDto {
	private Long id;
	private String codigo;
	private String descripcion;
	private Boolean activo;
	private String codigoEbs; 
	private String formatoSalida;
}
