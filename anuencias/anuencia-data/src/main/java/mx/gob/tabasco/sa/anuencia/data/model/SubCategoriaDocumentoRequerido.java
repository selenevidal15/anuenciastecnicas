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

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.Setter;

/**
 * Entidad recurso_documentos_requeridos
 * 
 * @author Efraín
 *
 */
@Entity
@Getter
@Setter
@Table(name = "subcategoria_documentos_requeridos")
public class SubCategoriaDocumentoRequerido {
	/**
	 * Identificador unico del RecursoDocumentoRequerido.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "subcategoria_documento_requerido_cve_seq", allocationSize = 1)
	@Column(name = "cve_subcategoria_documento_requerido")
	private Long id;
	
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean opcional;

	@ManyToOne
	@JoinColumn(name = "cve_subcategoria", nullable = false)
	@JsonBackReference("subCategoriaDocumentoRequeridos")
	private CatalogoSubCategorias subCategoria;

	@ManyToOne
	@JoinColumn(name = "cve_documento", nullable = false)
	private Documento documento;
	
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

}
