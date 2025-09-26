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
import javax.persistence.Transient;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_partidas")
public class CatalogoPartidas {
	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_partidas_cve_seq", allocationSize = 1)
	@Column(name= "cve_partida", nullable= false)
	private Long id;

	/**
	 * Codigo unico que identifica al catalogo.
	 */
	@Column(name="codigo_partida", nullable = false)
	private String codigo;

	/**
	 * Descripción detallada del catalogo.
	 */
	@Column(name="nombre_partida", nullable = false)
	private String nombre;
	
	@ManyToOne
	@JoinColumn(name="cve_ejercicio", nullable = false)
	private Ejercicio ejercicio;
	
	@Transient
	private String formatoSalida;
	
	public String getFormatoSalida() {
		String folio = "";
		 if(codigo != null && nombre != "") {
			 folio = codigo + '-' + nombre ;
			 
		 }else {
				return "";
		 }
	
		return folio;
	}
}
