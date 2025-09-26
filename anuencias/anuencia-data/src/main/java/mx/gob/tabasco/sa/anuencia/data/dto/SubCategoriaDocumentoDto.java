package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubCategoriaDocumentoDto {
	private Long id;
	private Long idDocumentoRequerido;
	private Long idAnuenciaLote;
	private String descripcion;
	private String nombre;
	private String ruta; 
	private Date fecha;
	private CatProveedoresDto proveedor;
	private Boolean borrado;
	private Boolean requiereProveedor;
	private String hashDocumento;
	private String numeroCertificado;
	private String selloDigital;
	private String numeroCertificadoOficio;
	private String selloDigitalOficio;
}
