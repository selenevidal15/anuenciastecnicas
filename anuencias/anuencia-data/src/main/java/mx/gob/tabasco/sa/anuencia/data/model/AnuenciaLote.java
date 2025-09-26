package mx.gob.tabasco.sa.anuencia.data.model;

import java.math.BigDecimal;
import java.util.Set;
import java.util.stream.Collectors;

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

/**
 * Entidad de anuencia de lotes
 * 
 * @author cmaig
 */
@Entity
@Getter
@Setter
@Table(name = "anuencia_lotes")
public class AnuenciaLote implements Cloneable {
	public static final String ENTIDAD_ANUENCIA_LOTE = "ANUENCIA_LOTES";
	public static final String ARRIBA = "ARRIBA";
	public static final String ABAJO = "ABAJO";
	/**
	 * Identificador unico de la anuencia lote.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencias_lotes_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia_lote")
	private Long id;

	/**
	 * Identificador unico de la relacion con la anuencia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia", nullable = false)
	private Anuencia anuencia;

	/**
	 * Numero del lote en cuestion
	 */
	@Column(name = "numero_lote", nullable = false)
	private Long numeroLote;

	/**
	 * Descripcion del lote en cuestion.
	 */
	@Column(name = "desc_lote", nullable = false)
	private String descripcionLote;
	
	/**
	 * Descripcion abreviada del lote en cuestion.
	 */
	@Column(name = "desc_lote_abrev", nullable = false)
	private String descripcionLoteAbrev;

	/**
	 * Cantidad del lote en cuestion.
	 */
	@Column(name = "cantidad", nullable = false)
	private Long cantidad;

	/**
	 * Precio unitario que se captura del lote
	 */
	@Column(name = "precio_unitario", nullable = false)
	private BigDecimal precioUnitario;

	/**
	 * Valor unitario del lote a 2 decimales (campo previo facturacion)
	 */
	@Column(name = "valor_unitario", nullable = false)
	private BigDecimal valorUnitario;

	/**
	 * Base para el calculo del IVA (campo previo facturacion)
	 */
	@Column(name = "base_calculo_iva", nullable = false)
	private BigDecimal baseCalculoIva;

	/**
	 * Impuesto IVA del lote (campo previo facturacion)
	 */
	@Column(name = "iva", nullable = false)
	private BigDecimal iva;

	/**
	 * Precio final del lote (incluye IVA) por unidad
	 */
	@Column(name = "precio_final", nullable = false)
	private BigDecimal precioFinal;

	/**
	 * Monto total del lote
	 */
	@Column(name = "monto", nullable = false)
	private BigDecimal monto;

	/**
	 * Indica si el lote esta activo. Los valores aceptados son: True o False
	 */
	@Column(nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;

	@ManyToOne
	@JoinColumn(name = "cve_proyecto", nullable = true)
	private CatalogoProyectos proyecto;

	@ManyToOne
	@JoinColumn(name = "cve_partida", nullable = true)
	private CatalogoPartidas partida;
	
	@ManyToOne
	@JoinColumn(name = "cve_articulo", nullable = true)
	private CatalogoArticulos articulo;

	@ManyToOne
	@JoinColumn(name = "cve_categoria", nullable = false)
	private CatalogoCategorias categoria;

	@ManyToOne
	@JoinColumn(name = "cve_subcategoria", nullable = false)
	private CatalogoSubCategorias subCategoria;

	/**
	 * Descripcion de la categoria en caso de usar la categoria comodin.
	 */
	@Column(name = "desc_categoria", nullable = true)
	private String descripcionCategoria;

	/**
	 * Descripcion del lote en cuestion.
	 */
	@Column(name = "desc_subcategoria", nullable = true)
	private String descripcionSubCategoria;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "anuenciaLote")
	@JsonManagedReference("subCategoriaDocumentos")
	private Set<SubCategoriaDocumento> documentos;

	@ManyToOne
	@JoinColumn(name = "cve_unidad_medida", nullable = false)
	private CatalogoUnidadMedida unidadMedida;

	@Override
	public Object clone() {
		AnuenciaLote lote = null;
		try {
			lote = (AnuenciaLote) super.clone();

			lote.documentos = this.documentos.stream().map(doc -> {
				return (SubCategoriaDocumento) doc.clone();
			}).collect(Collectors.toSet());
		} catch (CloneNotSupportedException e) {
			return new AnuenciaLote();
		}

		return lote;
	}
}
