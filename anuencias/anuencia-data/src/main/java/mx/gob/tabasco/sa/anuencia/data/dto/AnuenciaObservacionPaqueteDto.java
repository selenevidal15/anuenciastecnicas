package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaObservacionPaqueteDto {
	private Long id;
	private String estatusPaquete;
	private String formatoSalidaEstatus;
	private Date fechaRegistro;
	private String usuarioRegistro;
	private Date fechaSolventa;
	private String usuarioSolventa;
	private Date fechaEnvio;
	private String usuarioEnvio;
	private Date fechaAprueba;
	private String usuarioAprueba;
	private Long idAnuencia;
	
	private ProcesoDto proceso;
	private ProcesoNodoDto compuerta;
	private ProcesoNodoDto actividad;
	private String codigoEvento;
	
	private String nombreUsuarioRegistro;
	private String nombreUsuarioEnvio;
	private String nombreAprueba;
	private String nombreSolventa;
}
