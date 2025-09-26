package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "anuencia_observacion_paquete")
public class AnuenciaObservacionPaquete implements Cloneable{
	/**
	 * Identificador unico de la entidad de anuencia observacion paquete.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencia_observacion_paquete_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia_observacion_paquete")
	private Long id;
	
	/**
	 * Identificador unico de la relacion con la Anuencia.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia",nullable = false, updatable = false)
	private Anuencia anuencia;
	
	/**
	 * Identificador unico de la relacion con el estatus de la observacion.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_estatus_observacion")
	private EstatusObservacion estatusObservacion;
	
	/**
	 * Fecha de registro del paquete de observacion
	 */
	@Column(name="fecha_registro", nullable = false, updatable = false)
	private Date fechaRegistro;
	
	/**
	 * Usuario quien registra le paquete.
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_registro")
	private User usuarioRegistro;
	
	/**
	 * Fecha de registro del paquete
	 */
	@Column(name="fecha_solventa")
	private Date fechaSolventa;
	
	/**
	 * Identificador con el usuario que solventa la observacion.
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_solventa")
	private User usuarioSolventa;
	
	/**
	 * Fecha de envio del paquete de observacion.
	 */
	@Column(name="fecha_envio")
	private Date fechaEnvio;
	
	/**
	 * Usuario quien envia el paquete de observaciones
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_envio")
	private User usuarioEnvio;
	
	/**
	 * Fecha de aprobacion del paquete de observaciones
	 */
	@Column(name="fecha_aprueba")
	private Date fechaAprueba;
	
	/**
	 * Usuario quien aprueba el paquete de observaciones.
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_aprueba")
	private User usuarioAprueba;
	
	   
    /**
     * Relacion con la anuencia observacion.
     */
    @OneToMany(mappedBy = "anuenciaObservacionPaquete", cascade = CascadeType.ALL)
    //private Set<AnuenciaObservacion> observaciones;
    Set<AnuenciaObservacion> observaciones;
    
    @Override
   	public Object clone() {
       	AnuenciaObservacionPaquete observacionPaquete = null;
       	try {
       		observacionPaquete = (AnuenciaObservacionPaquete) super.clone(); 
       	}
       	catch(CloneNotSupportedException e) {
       		return new AnuenciaObservacionPaquete();    		
       	}
       	    	
       	return observacionPaquete;
       }
}
