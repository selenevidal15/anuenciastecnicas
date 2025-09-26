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

@Entity
@Getter
@Setter
@Table(name = "plantilla_copia_oficio")
public class PlantillaCopiaOficio {
	/**
     * Identificador unico de la plantilla.
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "plantilla_copia_oficio_cve_seq", allocationSize = 1)
	@Column(name = "cve_plantilla_copia_oficio")
	private Long id;
	
	/**
	 * Usuario clave de usuario del encabezado del reporte.
	 */
	@ManyToOne
	@JoinColumn(name="cve_usuario")
	private User usuarioEncabezado;
	
	/**
	 * clave del la anuencia.
	 */
	@ManyToOne
	@JoinColumn(name="cve_anuencia")
	private Anuencia anuencia;
	
	/*
	 * orden del contenido de los usuario con c.c.p
	 */
	@Column(name = "orden", nullable = false)
	private Long orden;
	
	/*
	 *Tipo de oficio
	 */
	@Column(name = "tipo_copia_oficio", nullable = false)
	private String tipo;
}
