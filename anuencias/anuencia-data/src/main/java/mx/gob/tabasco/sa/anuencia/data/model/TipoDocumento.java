package mx.gob.tabasco.sa.anuencia.data.model;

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
@Table(name = "tipo_documento")
public class TipoDocumento {
	public static final String DOCUMENTOS_FIRMADOS = "DOCUMENTOS_FIRMADOS";
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tipo_documento_cve_tipo_documento_seq", allocationSize = 1)
	@Column(name = "cve_tipo_documento")
	private Long id;

	@Column(name = "desc_tipo_documento", nullable = false)
	private String descripcion;
	
	/*
	 * Relación unica con el catalogo de color
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="cve_color_tipo_documento")
	private CatalogoColores color;
	
	/*
	 * Relación unica con el catalogo de imagen
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="cve_imagen_tipo_documento")
	private CatalogoImagenes imagen;
	
	/**
     * Orden del tipo de documento 
     */
    @Column(name = "orden_tipo_documento", nullable = false)
    private Integer orden;
    
    @Column(name = "activo_tipo_documento", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
}
