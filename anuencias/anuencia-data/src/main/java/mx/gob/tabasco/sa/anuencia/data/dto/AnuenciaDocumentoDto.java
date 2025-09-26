package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnuenciaDocumentoDto {
	private Long id;
	private String nombreDocumento;
	private Long idAnuencia;
	private Long idDocRequerido;
	private String rutaDocumento;
	private String descTipoDocumento;
	private String descripcionDocumento;
	private Date fechaDocumento;
	private CatProveedoresDto proveedor;
	private Boolean borrado;
	private Boolean requiereProveedor;
	private Boolean transaccionObservacion;
	private String hashDocumento;
	private String numeroCertificado;
	private String selloDigital;
	private String numeroCertificadoOficio;
	private String selloDigitalOficio;
}
