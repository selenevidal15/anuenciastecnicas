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
@Table(name = "subtipo_documento")
public class SubtipoDocumento {
	/**
     * Identificador unico del subtipo de documento
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "subtipo_documento_cve_seq", allocationSize = 1)
	@Column(name = "cve_subtipo_documento")
	private Long id;
	
	/**
     * Descripción del subtipo de documento 
     */
    @Column(name = "desc_subtipo_documento", nullable = false)
    private String descripcion;
    
	/**
     * Orden del subtipo de documento 
     */
    @Column(name = "orden_tipo_subdocumento", nullable = false)
    private Integer orden;
    
    /*
	 * Relación unica con el tipo de documento
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="cve_tipo_documento", nullable = false)
	private TipoDocumento tipoDocumento;
	
	/*
	 * Relación unica con el catalogo de color
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="cve_color_subdocumento")
	private CatalogoColores color;
	
	/*
	 * Relación unica con el catalogo de imagen
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="cve_imagen_subdocumento")
	private CatalogoImagenes imagen;
	
    @Column(name = "activo_subtipo_documento", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

}
