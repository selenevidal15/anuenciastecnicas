package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

import javax.persistence.Column;

public class Mtto {
	/**********************************************************
	 * CAMPOS DE CONTROL.  ************************************
	 * ********************************************************
	 */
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
	private Date   fechaMtto;
}
