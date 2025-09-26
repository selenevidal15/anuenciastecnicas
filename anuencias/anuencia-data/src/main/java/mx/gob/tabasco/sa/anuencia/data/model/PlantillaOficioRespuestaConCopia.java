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
@Table(name = "plantilla_oficio_respuesta_con_copia")
public class PlantillaOficioRespuestaConCopia {

	/**
     * Identificador unico de la PlantillaOficioRespuestaConCopia.
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "plantilla_oficio_respuesta_con_copia_cve_seq", allocationSize = 1)
	@Column(name = "cve_con_copia")
	private Long id;
	
	/*
	 * Titulo de grado de estudio por el con copia.
	 */
	@Column(name = "titulo_usuario_con_copia", nullable = false)
	private String titulo;
	
	/*
	 * Nombre completo del usuario con copia.
	 */
	@Column(name = "nombre_usuario_con_copia", nullable = false)
	private String nombreCompleto;
	
	/*
	 * Cargo del usuaro.
	 */
	@Column(name = "cargo_usuario_con_copia", nullable = false)
	private String cargo;
	
	/*
	 * orden en el que apareceran en el reporte.
	 */
	@Column(name = "orden", nullable = false)
	private Integer orden;
	
	/**
	 * relacion con la plantilla oficio.
	 */
	@ManyToOne
	@JoinColumn(name="cve_plantilla_oficio")
	private PlantillaOficio plantillaOficio;
	
	
	/**
	 * relacion con la plantilla solicitud.
	 */
	@ManyToOne
	@JoinColumn(name="cve_plantilla_solicitud")
	private PlantillaSolicitud plantillaSolicitud;
	
}
