package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

/**
 * Mapeo de la entidad de Tabla
 * @author cmaig
 *
 */
@Entity
@Getter
@Setter
@Table(name = "tabla")
public class Tabla {

	/**
	 * Identificador unico de la entidad de Tabla.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tabla_cve_tabla_seq", allocationSize = 1)
	@Column(name = "cve_tabla")
	private Long id;

	/**
	 * Codigo de la tabla.
	 */
	@Column(name = "codigo_tabla", nullable = false, updatable = false)
	private String codigo;

	/**
	 * Descripcion de la tabla.
	 */
	@Column(name = "desc_tabla", nullable = false)
	private String descripcion;

}
