package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
//@IdClass(PermisoPk.class)
public class Permiso {

	
	@ManyToOne
	@JoinColumn(name = "idaccion", nullable = false,insertable = false, updatable = false)
	private Accion accion;

	/**
	 * Identificador del rol que esta sujeta el permiso
	 */
	
	@ManyToOne
	@JoinColumn(name = "idrol", nullable = false,insertable = false, updatable = false)
	private Rol rol;

	/**
	 * Identificador del modulo
	 */

	@ManyToOne
	@JoinColumn(name = "idmodulo", nullable = true,insertable = false, updatable = false)
	private Modulo modulo;
	
	@EmbeddedId
	private PermisoPk id;
}
