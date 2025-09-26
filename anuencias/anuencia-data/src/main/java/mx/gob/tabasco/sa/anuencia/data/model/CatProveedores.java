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

@Entity
@Getter
@Setter
@Table(name = "cat_proveedores")
public class CatProveedores {
	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_proveedores_cve_seq", allocationSize = 1)
	@Column(name= "cve_proveedor", nullable= false)
	private Long id;

	/**
	 * Rfc del proveedor.
	 */
	@Column(name="rfc_proveedor", nullable = false)
	private String rfc;

	/**
	 * Nombre del proveedor.
	 */
	@Column(name="nombre_proveedor", nullable = false)
	private String nombre;
}
