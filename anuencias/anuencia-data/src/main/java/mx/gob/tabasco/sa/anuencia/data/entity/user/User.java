package mx.gob.tabasco.sa.anuencia.data.entity.user;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "auth_user")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "genSeqUser")
	@SequenceGenerator(name = "genSeqUser", sequenceName = "auth_user_id_seq", allocationSize = 1)
	private Long id;
	private String username;
	private String password;

	@Column(name = "last_login", nullable = false)
	private Date fechaActualizacion;

	@Column(name = "is_superuser", nullable = true)
	private Boolean isSuperUser;

	@Column(name = "first_name", nullable = false)
	private String nombre;

	@Column(name = "last_name", nullable = false)
	private String apellido;

	private String email;

	@Column(name = "is_staff", nullable = true)
	private Boolean istaff;

	@Column(name = "date_joined", nullable = true)
	private Date fechaRegistro;

	@Column(nullable = true)
	private Boolean completado;

	private String curp;
	private String telefono;

	@Column(name = "datos_actualizados", nullable = true)
	private Boolean datosActualizados;

	// @ManyToOne
	// @JoinColumn(name = "tipo_usuario", nullable = true)
	// private TipoUusario tipoUsuario;

	// @ManyToOne
	// @JoinColumn(name = "dependencia_id", nullable = true)
	// private dependencia

	private String puesto;

	@Column(name = "existe_nomina", nullable = true)
	private Boolean existeNomina;

	// @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	// @JoinTable(name = "usuariorol", joinColumns = {
	// @JoinColumn(name = "idusuario", nullable = false, updatable = false) },
	// inverseJoinColumns = {
	// @JoinColumn(name = "idrol", nullable = false, updatable = false) })
	// private Set<Role> roles;
}
