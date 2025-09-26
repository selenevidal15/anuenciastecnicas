package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CatalogoEntidadesDto {
	private Long id;

	private String descripcion;

	private String codigo;

	private String formatoSalida;

	private Boolean activo;
	
	private String rfc;

	private String logo;

	private Long idTipoEntidad;

	private String descripcionTipoEntidad;

	private CatalogoImagenesDto logotipo;

	private String codigoEquivalente;

	private String claveEntidad;

	private String formatoSalidaHtml;
	
	private Boolean leyendaAnual;
	
	private String ebsOracle;
}
