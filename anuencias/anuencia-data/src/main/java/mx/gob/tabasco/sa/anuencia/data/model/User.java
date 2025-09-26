package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Transient;
import java.util.Date;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.Type;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor 
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(name = "usuario")
public class User {
    /**
     * Identificador unico para el registro del usuario
     */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
    @SequenceGenerator(name = "seqGen", sequenceName = "usuario_id_seq",
                       allocationSize = 1)
    private Long    id;

    /**
     * Nombre que identifica al usuario
     */
    @Column(nullable = false, updatable = false, unique = true)
    private String  usuario;

    /**
     * Nombre completo que identifica al usuario
     */
	@Column(name = "nombre", nullable = false)
    private String  nombreUsuario;

    /**
     * Apellido paterno del usuario
     */
    @Column(nullable = false)
    private String  apellidoPaterno;
    
    /**
     * Apellido materno del usuario.
     */
    @Column(nullable = false)
    private String  apellidoMaterno;
    
    /**
     * Titulo del usuario.
     */
    private String  tituloAbreviado;
    /**
     * Contrase�a del usuario
     */
    @Column(nullable = false)
    private String  password;

    /**
     * Indica si el usuario esta activo. Los valores aceptados son: True o False
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

    /**
     * Fecha en la cual expira la cuenta de usuario
     */
    private Date    fechaExpiraCuenta;

    /**
     * Fecha en la cual expira la contrase�a del usuario
     */
    private Date    fechaExpiraPass;

    /**
     * Fecha de registro del usuario en base de datos
     */
    @Column(nullable = false, updatable = false)
    private Date    fechaRegistro;

    /**
     * Bandera que indica si el usuariop puede ser editado desde la interfaz de
     * usuario y roles.
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean editable;
   
    /**
     * Rfc del usuario
     */
    private String rfc;
    
    /**
     * Correo del usuario
     */
    private String correo;
    
    /**
     * telefono del usuario
     */
    private String telefono;
	
    /**
     * Area administrativa en la que esta asignado el usuario.
     */
    @ManyToOne
	@JoinColumn(name="cve_area_administrativa")
	private CatalogoAreaAdministrativa areaAdministrativa;
    
    /**
     * Entidad en la que esta asignado el usuario.
     */
    @ManyToOne
	@JoinColumn(name="cve_entidad")
	private CatalogoEntidades catalogoEntidades;
    
    /**
     * Imagen asociada a el isiario el usuario.
     */
    @ManyToOne
	@JoinColumn(name="cve_imagen")
	private CatalogoImagenes catalogoImagenes;
    
    @Column(name = "telefono_verificado", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean telefonoVerificado;
    
    @Column(name = "correo_verificado", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean correoVerificado;
    
    @Column(name = "correoinstitucional_verificado", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean correoInstitucionalVerificado;
    
    @Column(name = "recibe_notificacion_telefono", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean recibeNotificacionTelefono;
    
    @Column(name = "recibe_notificacion_correoinstitucional", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean recibeNotificacionCorreoInstitucional;
    
    @Column(name = "recibe_notificacion_correo", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean recibeNotificacionCorreo;
    
    @Column(name = "no_preguntar_telefono", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean noPreguntarTelefono;
    
    @Column(name = "no_preguntar_correoinstitucional", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean noPreguntarCorreoInstitucional;
    
    @Column(name = "no_preguntar_correo", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean noPreguntarCorreo;
    
    /**
     * calle del usuario
     */
    private String calle;
    
    /**
     * numero de casa del usuario
     */
    private String numero;
    
    /**
     * colonia del usuario
     */
    private String colonia;
    
    /**
     * localidad del usuario
     */
    private String localidad;
    
    /**
     * codigo postal del usuario
     */
    private String codigoPostal;
    
    /**
     * telefono de la oficina del usuario
     */
    private String telefonoOficina;
    
    /**
     * telefono de la casa del usuario
     */
    private String telefonoCasa;
    
    /**
     * extension telefonica del usuario
     */
    private String extension;
    
    /**
     * Fax del usuario
     */
    private String fax;
    
    /**
     * curp del usuario
     */
    private String curp;
     
    /**
     * Correo Institucional del usuario
     */
    private String correoinstitucional;
    
    /**
     * Area administrativa en la que esta asignado el usuario.
     */
    @ManyToOne
	@JoinColumn(name="cve_municipio")
	private Municipio municipio;
	
    @Transient
    @Formula("translate(trim(nombre) || ' ' || trim(apellidoPaterno) || ' ' || coalesce(trim(apellidoMaterno),' '),'����������������������','aeiouAEIOUaeiouAEIOUnN')")
    String nombreCompleto;

    public String getNombreCompleto() {
    	return this.nombreUsuario + ' ' + this.apellidoPaterno + ' ' + (this.apellidoMaterno != null ? this.apellidoMaterno :"");
    }
    
    /**
     * Define true si la cuenta no ha expirado
     * 
     * @return
     */
    public Boolean getAccountNonExpired() {
        if (this.fechaExpiraCuenta != null) {
            if (this.fechaExpiraCuenta.getTime() < new Date().getTime()) {
                return false;
            } else {
                return true;
            }
        } else {
            return true;
        }
    }

    /**
     * Define true si la contrase�a no ha expirado
     * 
     * @return true|false
     */
    public Boolean getCredentialsNonExpired() {
        if (fechaExpiraPass != null) {
            if (fechaExpiraPass.getTime() < new Date().getTime()) {
                return false;
            } else {
                return true;
            }
        } else {
            return true;
        }
    }

    /**
     * Define true si la cuenta no esta bloqueada
     */
    public Boolean getAccountNonLocked() {
        return activo;
    }

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(name = "usuario_rol",
               joinColumns = { @JoinColumn(name = "idusuario", nullable = false,
                                           updatable = false) },
               inverseJoinColumns = {
                       @JoinColumn(name = "idrol", nullable = false,
                                   updatable = false) })
    private Set<Rol> rol;
    
    /**
	 * Personas a las que se marca copia de los oficios
	 */
	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
	Set<UsuarioConCopia> conCopias;
	
	 /**
     * Cargo del usuario
     */
    private String puesto;
}
