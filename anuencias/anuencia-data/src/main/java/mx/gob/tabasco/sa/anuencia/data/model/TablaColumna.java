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

import lombok.Getter;
import lombok.Setter;

/**
 * Mapeo de la entidad de TablaColumna.
 * @author cmaig
 */
@Entity
@Getter
@Setter
@Table(name = "tabla_columna")
public class TablaColumna {
	/**
	 * Identificador unico de la entidad tabla_columna.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tabla_columna_cve_tabla_columna_seq", allocationSize = 1)
	@Column(name = "cve_tabla_columna")
	private Long id;

	/**
	 * Identificador unico de la relacion con la Tabla.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_tabla", nullable = false)
	private Tabla tabla;

	/**
	 * Nombre de la columna a observar.
	 */
	@Column(name = "desc_columna", nullable = false)
	private String columna;

	/**
	 * Nombre de la salida del nombre de la columna a observar.
	 */
	@Column(name = "etiqueta_columna", nullable = false)
	private String etiqueta;

	/**
	 * Orden de presentacion de las columnas a observar.
	 */
	@Column(name = "orden", nullable = false)
	private Long orden;
	
	/**
	 * Orden de presentacion de las columnas a observar.
	 */
	@Column(name = "metodo", nullable = false)
	private String metodoPrincipal; 
	
	/**
	 * Orden de presentacion de las columnas a observar.
	 */
	@Column(name = "clase")
	private String clazz;
	
	@Column(name = "metodo_adicional")
	private String metodoAdicional;
}
