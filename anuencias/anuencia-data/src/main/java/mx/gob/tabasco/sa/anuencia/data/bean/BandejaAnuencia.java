package mx.gob.tabasco.sa.anuencia.data.bean;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BandejaAnuencia {
	

	private Long id;
	private String codigoTipoAnuencia;
	private String codigoEstatusAnuencia;
	private String numeroOficioRespuestaAnuencia;
	private Date fechaSolicitud;
	private String formatoSalidaEntidad;
	private String formatoSalidaTipoAnuencia;
	private String usuarioSolicitante;
	private Integer cantidadLotesAnuencia;
	private BigDecimal montoTotalAnuencia;
	private Short preValidacion;
	private String justificacion;
	private String formatoSalidaEstatusAnuencia;
	private Date fechaMovimiento;
	private BigInteger cuentaObservacion;
	
	
	public BandejaAnuencia(Long id, String codigoTipoAnuencia, String codigoEstatusAnuencia,
			String numeroOficioRespuestaAnuencia, Date fechaSolicitud, String formatoSalidaEntidad, String formatoSalidaTipoAnuencia,
			String usuarioSolicitante, Integer cantidadLotesAnuencia, BigDecimal montoTotalAnuencia,
			Short preValidacion, String justificacion, String formatoSalidaEstatusAnuencia, Date fechaMovimiento, BigInteger cuentaObservacion) {
		super();
		this.id = id;
		this.codigoTipoAnuencia = codigoTipoAnuencia;
		this.codigoEstatusAnuencia = codigoEstatusAnuencia;
		this.numeroOficioRespuestaAnuencia = numeroOficioRespuestaAnuencia;
		this.fechaSolicitud = fechaSolicitud;
		this.formatoSalidaEntidad = formatoSalidaEntidad;
		this.formatoSalidaTipoAnuencia = formatoSalidaTipoAnuencia;
		this.usuarioSolicitante = usuarioSolicitante;
		this.cantidadLotesAnuencia = cantidadLotesAnuencia;
		this.montoTotalAnuencia = montoTotalAnuencia;
		this.preValidacion = preValidacion;
		this.justificacion = justificacion;
		this.formatoSalidaEstatusAnuencia = formatoSalidaEstatusAnuencia;
		this.fechaMovimiento = fechaMovimiento;
		this.cuentaObservacion = cuentaObservacion;
	}	

}
