package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class NotificacionesDto {
	
	private Long id;
	private Date fechaInicio;
	private Date fechaFin;
	private String notificacionAbreviada;
	private String notificacion;
	private Boolean activo;
	
}
