package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.MappedSuperclass;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class CamposControl {
	// Campos de control

	@Column(name = "ip_publica")
	private String ipPublica;

	@Column(name = "ip_pc_mtto")
	private String ipPcMtto;

	@Column(name = "nombre_pc_mtto")
	private String nombrePcMtto;

	@Column(name = "cve_usuario_so_mtto")
	private String cveUsuarioSOMtto;

	@Column(name = "cve_usuario_mtto")
	private String cveUsuarioMtto;

	@Column(name = "nombre_aplicacion_mtto")
	private String nombreAplicacionMtto;

	@Column(name = "fecha_mtto")
	private Date fechaMtto;
}
