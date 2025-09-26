package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Data;

@Data
@JsonInclude(Include.NON_NULL)
public class FlujoDto {
	private Long id;

	private String codigo;

	private String descripcion;

	private String formatoSalida;

	private boolean activo;

	private Date fechaRegistro;

	private Set<NodoDto> nodos;

}
