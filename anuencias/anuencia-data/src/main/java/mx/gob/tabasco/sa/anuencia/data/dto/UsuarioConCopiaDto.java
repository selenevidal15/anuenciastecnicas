package mx.gob.tabasco.sa.anuencia.data.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioConCopiaDto {
	private Long id;
	private String titulo;
	private String nombre;
	private String cargo;
	private Boolean activo;
	private String usuario;
	private Integer orden;
}
