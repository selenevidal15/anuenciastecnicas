package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "usuarios_firmantes")
public class UsuarioFirmante {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "usuarios_firmantes_id_usuario_firmante_seq", allocationSize = 1)
	@Column(name = "id_usuario_firmante")
	private Long id;
	
	@Column(name="nombre_usuario")
	private String nombre;
	
	@ManyToOne
	@JoinColumn(name = "cve_usuario")
	private User usuario;
		
	@Column(name="num_certificado")
	private String numCertificado;
	
	@Column(name = "activo", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	@Column(name = "titulo_usuario")
	private String tituloUsuario;
	
	@Column(name = "archivo_cer_pem")
	private String archivoCerPem;
	
	@Column(name = "archivo_key_pem")
	private String archivoKeyPem;
	
	@Column(name = "archivo_pfx")
	private String archivoPfx;
	
	@Column(name = "ceroriginal")
	private String cerOriginal;
	
	@Column(name = "keyoriginal")
	private String keyOriginal;
	
	@Column(name = "contrasenia_sat")
	private String contraseniaSat;
	
	@Column(name = "cargo_usuario_firmante")
	private String cargoUsuarioFirmante;
	
	/*@Column(name = "firma_asignada")
	private String firmaAsignada;*/
	
	@Column(name = "vigencia_certificado")
	private Date vigenciaCertificado;
	
	@Column(name = "fecha_validacion")
	private Date fechaValidacion;
	
	@ManyToOne
	@JoinColumn(name = "cve_tipo_firmante")
	private CatalogoTipoFirma catalogoTipoFirma;
}
