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

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_proyectos")
public class CatalogoProyectos {
	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_proyectos_cve_seq", allocationSize = 1)
	@Column(name= "cve_proyecto", nullable= false)
	private Long id;

	/**
	 * Codigo unico que identifica al catalogo.
	 */
	@Column(name="codigo_proyecto", nullable = false)
	private String codigo;

	/**
	 * Descripción detallada del catalogo.
	 */
	@Column(name="nombre_proyecto", nullable = false)
	private String nombre;
	
	@ManyToOne
	@JoinColumn(name="cve_entidad", nullable = false)
	private CatalogoEntidades entidad;
	
	@ManyToOne
	@JoinColumn(name="cve_ejercicio", nullable = false)
	private Ejercicio ejercicio;
	
	@ManyToOne
	@JoinColumn(name="cve_programa_presupuestal")
	private CatalogoPrograma programa;
	
	
	@ManyToOne
	@JoinColumn(name="cve_area_administrativa")
	private CatalogoAreaAdministrativa areaAdministrativa;
	
	// si gasto es de tipo inversion es true y si es de corriente es de false.
    @Column(name="gasto_corriente")
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean gastoCorriente;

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
