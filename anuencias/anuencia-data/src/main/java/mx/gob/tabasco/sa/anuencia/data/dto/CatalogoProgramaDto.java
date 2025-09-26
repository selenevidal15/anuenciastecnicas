package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
@Getter
@Setter
public class CatalogoProgramaDto {
	private Long id;
	private String codigo;
	private String descripcion;
	private int nivel;
	private boolean activo;
	private int orden;
	private String formatoSalida;
}
