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
@Table(name = "cat_entidad")
public class CatalogoEntidades {
	/**
     * Identificador unico del catalogo de entidades
     */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_entidad_cve_seq", allocationSize = 1)
	@Column(name = "cve_entidad")
	private Long id;

	/*
	 * descripción de la entidad
	 */
	@Column(name = "desc_entidad", nullable = false)
	private String descripcion;

	/**
     * Codigo unico que identifica paera desc_entidad.
     */
    @Column(name = "codigo_entidad", nullable = false, unique = true, updatable = false)
    private String codigo;

    /**
     * Formato con el que se imprime el catalogo, puede contener tags HTML.
     */
    @Column(name = "formatosalida_entidad", nullable = false)
    private String formatoSalida;

    /**
     * Bandera booleana que indica si el catalogo esta activo.
     */
    @Column(name = "activo_entidad", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;


    /**
     * Rfc.
     */
    @Column(name = "rfc", nullable = false)
    private String rfc;

    /**
     * Logotipo de la dependencia.
     */
    @Column(name = "logo", nullable = false)
    private String logo;

	/**
	 * Identificador unico de la relacion con la tabla Entidad.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_tipo_entidad", nullable = false)
	private TipoEntidad tipoEntidad;

	/**
	 * Identificador unico de la relacion con la tabla CatalogoImagenes
	 * */
	@ManyToOne
	@JoinColumn(name = "cve_cat_imagen", nullable = true)
	private CatalogoImagenes logotipo;

	/**
     * Codigo equivalente de la entidad.
     */
	@Column(name = "codigo_equivalente", nullable = true, unique = true)
	private String codigoEquivalente;
	
	/**
     * Codigo equivalente de la entidad.
     */
	@Column(name = "clave_entidad", nullable = true, unique = true)
	private String claveEntidad;
	
	
	/**
     * Codigo equivalente de la entidad.
     */
	@Column(name = "ebs_oracle")
	private String ebsOracle;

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
	

	  /**
     * Bandera booleana que indica si la entidad mostrara la leyenda anual.
     */
    @Column(name = "leyenda_anual_entidad", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean leyendaAnual;
}
