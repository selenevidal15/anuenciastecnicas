package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CamposControlDto {
	// Campos de control
	private String ipPublica;
	private String ipPcMtto;
	private String nombrePcMtto;
	private String cveUsuarioSOMtto;
	private String cveUsuarioMtto;
	private String nombreAplicacionMtto;
	private Date fechaMtto;
}
