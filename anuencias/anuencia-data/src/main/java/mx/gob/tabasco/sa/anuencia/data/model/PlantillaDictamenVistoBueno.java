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

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "plantilla_dictamen_visto_bueno")
public class PlantillaDictamenVistoBueno {
	/**
     * Identificador unico de la plantilla.
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "plantilla_dict_vb_cve_seq", allocationSize = 1)
	@Column(name = "cve_plantilla_dictamen_visto_bueno")
	private Long id;
	
	
	/*
	 * Nombre del logo del encabezado del reporte.
	 */
	@ManyToOne
	@JoinColumn(name="cve_imagen", nullable = false)
	private CatalogoImagenes logo; 

	
	/**
	 * Usuario clave de usuario del encabezado del reporte.
	 */
	@ManyToOne
	@JoinColumn(name="cve_usuario_encabezado")
	private User usuarioEncabezado;
	
	/*
	 * FUndamento legal del reporte.
	 */
	@Column(name = "fundamento_legal", nullable = false)
	private String fundamentoLegal; 
	
	/*
	 * Dictamen del reporte
	 */
	@Column(name = "dictamen", nullable = false)
	private String dictamen; 
	/*
	 * Pie de plantilla del reporte.
	 */
	@Column(name = "pie_plantilla", nullable = false)
	private String piePlantilla; 
	
	/*
	 * Nota del reporte.
	 */
	@Column(name = "nota_plantilla", nullable = false)
	private String notaPlantilla; 

    /**
     * Area administrativa.
     */
    @ManyToOne
	@JoinColumn(name="cve_area_administrativa")
	private CatalogoAreaAdministrativa areaAdministrativa;
    
	/**
	 * Fecha de inicio de vigencia de la plantilla.
	 */
    @Column(name = "fecha_inicio_vigencia")
    private Date fechaInicioVigencia;
    
	/*
	 *Tipo de plantilla.
	 */
	@Column(name = "tipo_plantilla", nullable = false)
	private String tipo; 
	
	/*
	 * Expresion del folio de respuesta.
	 */
	@Column(name = "folio_oficio_respuesta", nullable = false)
	private String folioOficioRespuesta; 
	
	/**
	 * Fecha de actualzicion de la plantilla.
	 */
    @Column(name = "fecha_actualizacion")
    private Date fechaActualizacion;
    
    @Column(name = "leyenda")
	private String leyenda;
	
}
