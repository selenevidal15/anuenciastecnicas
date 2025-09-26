package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModuloDto {
	private Long id;
	private String codigo;
	private String descripcion;
	private String formatoSalida;
	private String url;
	private String logo;
	private Integer orden;

	List<AccionDto> listaAccionDto;
}
