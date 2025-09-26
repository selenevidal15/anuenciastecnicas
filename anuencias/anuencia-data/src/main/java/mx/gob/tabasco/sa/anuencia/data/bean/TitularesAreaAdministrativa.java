package mx.gob.tabasco.sa.anuencia.data.bean;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TitularesAreaAdministrativa {
	
	private String codigoDependencia;
	private String descripcionDependencia;
	private String dependenciaAbrev;
	private String rol;
	private String nombre;
	private String cargo;
	private String correo;
	private String telefono1;
	private String telefono2;
	
	public TitularesAreaAdministrativa(String codigoDependencia, String descripcionDependencia, String dependenciaAbrev, String rol,
			String nombre, String cargo, String correo, String telefono1, String telefono2) {
		super();
		this.codigoDependencia = codigoDependencia;
		this.descripcionDependencia = descripcionDependencia;		
		this.dependenciaAbrev = dependenciaAbrev;
		this.rol = rol;
		this.nombre = nombre;
		this.cargo = cargo;
		this.correo = correo;
		this.telefono1 = telefono1;
		this.telefono2 = telefono2;
	}
	
}
