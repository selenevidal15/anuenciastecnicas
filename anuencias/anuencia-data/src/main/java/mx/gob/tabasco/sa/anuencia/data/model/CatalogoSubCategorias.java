package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name= "cat_subcategorias")
public class CatalogoSubCategorias {
	/**
	 * Identificador unico de la entidad CatalogoSubcategoria.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_subcategoria_cve_seq", allocationSize = 1)
	@Column(name = "cve_subcategoria")
	private Long id;
	
	/**
	 * Descripción de la subcategoria.
	 */
	@Column(name = "desc_subcategoria", nullable = false)
	private String descripcion;
	
	/**
	 * Orden de la subcategoria.
	 */
	@Column(name = "orden_subcategoria", nullable = false)
	private Integer orden;
	
	/**
	 * Identificador unico de la relacion con el catalogo de colores
	 */
	@ManyToOne
	@JoinColumn(name = "cve_color_subcategoria")
	private CatalogoColores color;
	
	/**
	 * Identificador unico de la relacion con el catalogo de imagenes
	 */
	@ManyToOne
	@JoinColumn(name = "cve_imagen_subcategoria")
	private CatalogoImagenes imagen;
	
	/**
	 * Identificador unico de la relacion con la categoria
	 */
	@ManyToOne
	@JoinColumn(name = "cve_categoria")
	private CatalogoCategorias categoria;
	
	
	@ManyToOne
	@JoinColumn(name = "cve_unidad_medida")
	private CatalogoUnidadMedida unidaMedida;
	
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
	
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "subCategoria")
	@JsonManagedReference("subCategoriaDocumentoRequeridos")
	private Set<SubCategoriaDocumentoRequerido> documentosRequeridos;
}
