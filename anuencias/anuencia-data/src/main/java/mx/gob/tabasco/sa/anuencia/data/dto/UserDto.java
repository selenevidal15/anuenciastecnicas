package mx.gob.tabasco.sa.anuencia.data.dto;

import java.util.Collection;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
	private Long id;
	private String usuario;
	private String nombreUsuario;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String nombreCompleto;
	private String tituloAbreviado;
	private Boolean activo;
	private String password;	
	private Date fechaExpiraCuenta;
	private Date fechaExpiraPass;
	private Boolean editable;
	private Date fechaRegistro;
	private String rfc;
	private String curp;
    private String correo;
    private String telefono;   
    private String calle;
    private String numero;
    private String colonia;
    private String localidad;
    private String codigoPostal;
    private String telefonoOficina;
    private String telefonoCasa;
    private String extension;
    private String puesto;
    private String fax;
    private String correoinstitucional;
    private MunicipioDto municipioDto;
    private CatalogoAreaAdministrativaDto catalogoAreaAdministrativaDto;
    private CatalogoEntidadesDto catalogoEntidadesDto;
	private Collection<RolDto> roles;
	private CatalogoImagenesDto imagen;
	private Boolean telefonoVerificado;
	private Boolean correoVerificado;
	private Boolean correoInstitucionalVerificado;
	private Boolean recibeNotificacionTelefono;
	private Boolean recibeNotificacionCorreoInstitucional;
	private Boolean recibeNotificacionCorreo;
	private Boolean noPreguntarTelefono;
	private Boolean noPreguntarCorreoInstitucional;
	private Boolean noPreguntarCorreo;
}
