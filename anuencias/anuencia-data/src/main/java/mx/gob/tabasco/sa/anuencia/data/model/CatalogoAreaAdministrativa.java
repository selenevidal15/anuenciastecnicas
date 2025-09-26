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
import javax.persistence.Transient;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_area_administrativa")
public class CatalogoAreaAdministrativa {
	/**
	 * Identificador unico del area administrativa
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_area_administrativa_cve_seq", allocationSize = 1)
	@Column(name = "cve_area_administrativa")
	private Long id;

	/**
	 * Codigo unico que identifica paera cat_area_administrativa.
	 */
	@Column(name = "codigo_area_administrativa", nullable = false, unique = true, updatable = false)
	private String codigo;

	/*
	 * descripción del area administrativa
	 */
	@Column(name = "desc_area_administrativa", nullable = false)
	private String descripcion;

	/*
	 * Relación unica con el catalogo de entidad
	 */
	@ManyToOne
	@JoinColumn(name = "cve_entidad", nullable = false)
	private CatalogoEntidades catalogoEntidades;
	
	/**
	 * Formato con el que se imprime el catalogo, puede contener tags HTML.
	 */
	@Column(name = "formatosalida_area_administrativa", nullable = false)
	private String formatoSalida;

	/**
	 * Bandera booleana que indica si el catalogo esta activo.
	 */
	@Column(name = "activo_area_administrativa", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	@Column(name = "titulo_titular")
	private String titulo_titular;	
	
	
	@Column(name = "titular")
	private String titular;
	
	
	@Column(name = "curp_titular")
	private String curp_titular;
	
	@Column(name = "rfc_titular")
	private String rfc_titular;
	
	/*
	 * descripción del puesto del area administrativa
	 */
	@Column(name = "desc_puesto_area_administrativa", nullable = false)
	private String puesto;

	/**
	 * calle del del Area Administrativa
	 */
	private String calle;

	/**
	 * numero de casa del Area Administrativa
	 */
	private String numero;

	/**
	 * colonia del Area Administrativa
	 */
	private String colonia;

	/**
	 * localidad del Area Administrativa
	 */
	private String localidad;

	/**
	 * codigo postal del Area Administrativa
	 */
	private String codigoPostal;

	/**
	 * telefono de la oficina del Area Administrativa
	 */
	private String telefonoOficina;

	/**
	 * extension telefonica del Area Administrativa
	 */
	private String extension;

	/**
	 * Fax del area administrativa
	 * */
	private String fax;
	
	/**
	 * Area administrativa en la que esta asignado el usuario.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_municipio")
	private Municipio municipio;
			
	private Integer nivel;
	
	@Column(name = "actualizado")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean actualizado;
	
	/*
	 * Relación unica con el catalogo de entidad para validacion de entidad propia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_entidad_propia")
	private CatalogoEntidades entidadPropia;

	@Transient
	private String formatoSalidaHtml;
	
	public String getFormatoSalidaHtml() {
		String folio = "";
		 if(codigo != null && descripcion != "") {
			 folio = codigo + '-' + descripcion ;
			 
		 }else {
				return "";
		 }
	
		return folio;
	}
	
}
