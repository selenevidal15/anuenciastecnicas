package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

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
@Table(name = "plantilla_oficio")
public class PlantillaOficio {
	/**
     * Identificador unico de la plantilla.
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "plantilla_oficio_cve_seq", allocationSize = 1)
	@Column(name = "cve_plantilla_oficio")
	private Long id;
	
	/*
	 * Nombre del logo del encabezado del reporte.
	 */
	@ManyToOne
	@JoinColumn(name="cve_imagen", nullable = false)
	private CatalogoImagenes logo; 

	/**
	 * Usuario clave de usuario del encabezado.
	 */
	@ManyToOne
	@JoinColumn(name="cve_usuario_encabezado")
	private User usuarioEncabezado;
	
	/*
	 * Contenido de la plantilla.
	 */
	@Column(name = "contenido_plantilla_oficio", nullable = false)
	private String contenidoPlantilla;
	

	/**
	 * Fecha de inicio de vigencia de la plantilla.
	 */
    @Column(name = "fecha_inicio_vigencia")
    private Date fechaInicioVigencia;
    
	/*
	 *Tipo de oficio
	 */
	@Column(name = "tipo_oficio", nullable = false)
	private String tipo; 
		
    
    /**
     * Estado de la entidad plantilla_oficio.
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
    @Column(name = "leyenda")
	private String leyenda;
}
