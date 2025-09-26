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

/**
 * Entidad cat_categorias
 * @author efraín
 *
 */
@Entity
@Getter
@Setter
@Table(name= "cat_categorias")
public class CatalogoCategorias {
	/**
	 * Identificador unico del catalogo de categorias.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_categorias_cve_seq", allocationSize = 1)
	@Column(name = "cve_categoria")
	private Long id;
	
	/**
	 * Descripcion de la categoría 
	 */
	@Column(name = "desc_categoria", nullable = false)
	private String descripcion;
	
	/**
	 * Orden de la categoría 
	 */
	@Column(name = "orden_categoria", nullable = false)
	private Integer orden;
	
	/**
	 * Identificador unico de la relacion el catalogo de colores
	 */
	@ManyToOne
	@JoinColumn(name = "cve_color_categoria")
	private CatalogoColores color;
	
	/**
	 * Identificador unico de la relacion el catalogo de imagenes
	 */
	@ManyToOne
	@JoinColumn(name = "cve_imagen_categoria")
	private CatalogoImagenes imagen;
	
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
}
