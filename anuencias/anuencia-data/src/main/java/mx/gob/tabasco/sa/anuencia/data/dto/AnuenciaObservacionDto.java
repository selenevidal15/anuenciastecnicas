package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaObservacionDto {
	private Long id;
	private Long idTablaColumna;
	private Long idAnuencia;
	private Long idAnuenciaLote;
	private String numeroLote;
	private Long idAnuenciaDocumento;
	private Long idSubCatDocumento;
	private String observacion;
	private String datoInicial;
	private String datoFinal;
	private Date fechaRegistro;
	private String usuarioRegistro;
	private String modulo;
	private long idPaqueteObservacion;
	private String justificacion;
	private String nombreColumna;
	private String etiquetaColumna;
	private String usuarioDatoFinal;
	private Date fechaDatoFinal;
	private TipoObservacionDto tipoObservacion;
	private String pivoteTipoObservacion;
	private Long pivoteIdLote;
	private String codigoEstatusObservacion;
	private String salidaEstatusObservacion;
	private String usuarioApruebaRechaza;
	private Date fechaApruebaRechaza;
	
	
	private String nombreUsuarioRegistro;
	private String nombreDatoFinal;
	private String nombreApruebaRechaza;
}
