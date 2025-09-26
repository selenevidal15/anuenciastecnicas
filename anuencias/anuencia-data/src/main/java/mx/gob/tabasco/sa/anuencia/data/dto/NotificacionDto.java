package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Data;

@Data
@JsonInclude(Include.ALWAYS)
public class NotificacionDto {
	private Long id;

	private String remitente;
	private String destinatario;
	private Date fechaRegistro;
	private Date fechaLectura;
	private String mensaje;
	private String codigoEstatusAnuencia;
	private String formatoSalidaEstatus;
	private Long idAnuencia;
	private String folioInterno;
}
