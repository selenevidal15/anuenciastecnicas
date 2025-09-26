package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioFirmanteDto {

	private Long id;	
	private String nombre;
	private String usuario;
	private Boolean activo;
	private String numCertificado;
	
	private String tituloUsuario;
	private String archivoCerPem;
	private String archivoKeyPem;
	private String archivoPfx;
	private String cerOriginal;
	private String keyOriginal;
	private String contraseniaSat;
	private String cargoUsuarioFirmante;
	//private String firmaAsignada;
	private Date vigenciaCertificado;
	private Date fechaValidacion;
	private Long catalogoTipoFirma;
	
	private String descripcionTipoFirma;
	
}
