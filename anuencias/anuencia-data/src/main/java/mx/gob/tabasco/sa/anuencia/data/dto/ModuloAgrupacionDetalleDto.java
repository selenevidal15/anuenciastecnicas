package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModuloAgrupacionDetalleDto {
	private Long id;
	private String codigo;
	private String formatoSalida;
	private Integer orden;
	
	List<ModuloDto> listaModulo;
}
