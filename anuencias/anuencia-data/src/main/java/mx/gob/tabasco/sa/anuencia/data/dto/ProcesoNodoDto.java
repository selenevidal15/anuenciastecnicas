package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProcesoNodoDto {
	private Long id;
	private Long idProceso;
	private NodoDto nodoDto;
	private Date fechaRegistro;
	private String codigoUsuarioRegistra;
	private String codigoAccion;

	// Campos que corresponden a los nodos de tipo actividad
	private String codigoTipoActividad;
	private String codigoUsuarioRealiza;
	private Date fechaRealiza;
	private String observacion;

	// Campos que corresponden a los nodos de tipo compuerta
	private String codigoTipoCompuerta;
	private String codigoUsuarioValida;
	private Date fechaValida;
	private String nombreSecuenciaSalida;

}
