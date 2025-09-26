package mx.gob.tabasco.sa.anuencia.data.model;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class PermisoPk implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name = "idaccion", nullable = false)
	public Accion accion;
	
	@ManyToOne
	@JoinColumn(name = "idrol", nullable = false)
	public Rol idrol;
	
	
	@ManyToOne
	@JoinColumn(name = "idmodulo", nullable = false)
	public Modulo modulo;
	
	  public PermisoPk() { }

	    @Override
	    public boolean equals(Object o) {
	        if ( this == o ) {
	            return true;
	        }

	        if ( o == null || getClass() != o.getClass() ) {
	            return false;
	        }

	        PermisoPk pk = (PermisoPk) o;
	        return Objects.equals(this.accion, pk.accion) &&
	        		Objects.equals(this.modulo, pk.modulo) &&
	        		Objects.equals(this.idrol, pk.getIdrol());
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(accion, modulo,idrol );
	    }
}
