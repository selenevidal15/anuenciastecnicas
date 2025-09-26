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

@Entity
@Getter
@Setter
@Table(name = "proyecto_partida")
public class ProyectoPartida {
	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "proyecto_partida_cve_seq", allocationSize = 1)
	@Column(name= "cve_proyecto_partida", nullable= false)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="cve_proyecto", nullable = false)
	CatalogoProyectos proyecto;
	
	@ManyToOne
	@JoinColumn(name="cve_partida", nullable = false)
	CatalogoPartidas partida;
	
	@Column(name="activo", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	   
}
