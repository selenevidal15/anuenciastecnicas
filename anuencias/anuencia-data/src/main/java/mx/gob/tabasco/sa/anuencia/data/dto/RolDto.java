package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RolDto {
	private Long id;
	private String codigo;
	private String formatosalida;
	private String descripcion;
	private Boolean activo;
	private Boolean asignadoUsuarios;
	private Date fecharegistro;
}
