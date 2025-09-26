package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class PeriodoAdministracionDto {
	private Long id;
	private String descripcion;
	private Date fechaInicio;
	private Date fechaFin;
	private String nombreImagenHeader;
	private String nombreImagenFooter;
	private String nombreImagenLogin;
	private String nombreLogotipoEntidad;
	private String nombreLogotipoEstado;
	private String numeroTelefono;
	private String extensionTelefonica;
	private String direccion;
	private UserDto usuarioDto;
	private Boolean activo;
}
