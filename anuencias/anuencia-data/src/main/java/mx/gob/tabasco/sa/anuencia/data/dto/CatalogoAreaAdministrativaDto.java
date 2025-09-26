package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CatalogoAreaAdministrativaDto {

	private Long id;

	private String codigo;

	private String descripcion;

	private String formatoSalida;

	private Boolean activo;

	private String titulo_titular;
	
	private String titular;
	private String curp_titular;
	
	private String rfc_titular;	
	
	private String puesto;	  					 

	private String calle;

	private String numero;

	private String colonia;

	private String localidad;

	private String codigoPostal;

	private String telefonoOficina;

	private String extension;
	
	private Long idEntidad;

	private String formatoSalidaEntidad;

	private String codigoEntidad;

	private Long idMunicipio;

	private String descripcionMunicipio;

	private String codigoMunicipio;
	
	private Long idEntidadFederativa;

	private String descripcionEntidadFederativa;

	private String codigoEntidadFederativa;
	
	private String formatoSalidaHtml;
	
	private Long idEntidadPropia;
	
	private Integer nivel;
	
	private Boolean actualizado;

}
