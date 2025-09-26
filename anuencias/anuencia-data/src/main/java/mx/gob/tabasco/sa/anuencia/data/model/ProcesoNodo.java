package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@DynamicUpdate
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@Table(name = "procesonodo")
public class ProcesoNodo implements Cloneable{
	/**
	 * Identificador unico del proceso
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "procesonodo_id_seq", allocationSize = 1)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "idproceso", nullable = false)
	@JsonBackReference("procesonodos")
	private Proceso proceso;
	
	@ManyToOne
	@JoinColumn(name = "idnodo", nullable = false)
	private Nodo nodo;

	/**
	 * Fecha de registro del procesonodo.
	 */
	@Column(nullable = false, updatable = false)
	private Date fechaRegistro;
	
	/**
	 * Identificador del usuario que realiza la actividad.
	 */
	@ManyToOne
	@JoinColumn(name = "idusuarioregistra", nullable = false)
	private User usuarioRegistra;
	
	@Override
	public Object clone() {
		ProcesoNodo procesoNodo = null;
		try {
			procesoNodo = (ProcesoNodo) super.clone(); 
		}catch (CloneNotSupportedException e){
			return new ProcesoNodo();
		}
		return procesoNodo;
	}
}
