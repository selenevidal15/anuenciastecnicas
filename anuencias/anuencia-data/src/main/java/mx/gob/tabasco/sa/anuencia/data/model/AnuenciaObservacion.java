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

/**
 * Mapeo de la entidad de anuencia_observacion.
 * 
 * @author cmaig
 */
@Entity
@Getter
@Setter
@Table(name = "anuencia_observaciones")
public class AnuenciaObservacion implements Cloneable{
	public static final String EVENTO_ELIMINAR = "ELIMINAR";
	public static final String EVENTO_ACTUALIZAR = "ACTUALIZAR";
	public static final String EVENTO_NUEVO = "GUARDAR";
	/**
	 * Identificador unico de la entidad de anuencia observacion.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencia_observacion_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia_observacion")
	private Long id;

	/**
	 * Identificador unico de la relacion con la Entidad TablaColumna
	 */
	@ManyToOne
	@JoinColumn(name = "cve_tabla_columna", nullable = false)
	private TablaColumna tablaColumna;

	/**
	 * Identificador unico de la relacion con la Anuencia.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia")
	private Anuencia anuencia;

	/**
	 * Identificador unico de la relacion con la anuencia lote.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia_lote")
	private AnuenciaLote anuenciaLote;

	@ManyToOne
	@JoinColumn(name = "cve_anuencia_documento")
	private AnuenciaDocumento anuenciaDocumento;

	@ManyToOne
	@JoinColumn(name = "cve_subcategoria_documento", nullable = true)
	private SubCategoriaDocumento subCatDocumento;

	/**
	 * Descripcion de la observacion.
	 */
	@Column(name = "observacion", nullable = false)
	private String observacion;

	/**
	 * Dato inicial antes de la observacion.
	 */
	@Column(name = "dato_inicial", nullable = false)
	private String datoInicial;

	/**
	 * Dato final despues de la observacion fue solventada.
	 */
	@Column(name = "dato_final")
	private String datoFinal;

	/**
	 * Fecha de registro de la observacion.
	 */
	@Column(name = "fecha_registro", nullable = false, updatable = false)
	private Date fechaRegistro;

	/**
	 * Usuario quien esta realizando el registro
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_registro", nullable = false, updatable = false)
	private User usuarioRegistro;

	/**
	 * Paquete al que pertenece la observacion.
	 */

	@ManyToOne
	@JoinColumn(name = "cve_anuencia_observacion_paquete", nullable = false)
	private AnuenciaObservacionPaquete anuenciaObservacionPaquete;

	/**
	 * Ruta de acceso de alojamiento del archivo.
	 */
	@Column(name = "justificacion_a_no_aplica", nullable = false)
	private String justificacion;

	/**
	 * Usuario quien captura el dato final.
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_dato_final")
	private User usuarioDatoFinal;

	/**
	 * Fecha de captura del dato final.
	 */
	@Column(name = "fecha_dato_final")
	private Date fechaDatoFinal;

	/**
	 * Identificador unico con el tipo de observacion.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_tipo_observacion", nullable = false)
	private TipoObservacion tipoObservacion;
	
	/**
	 * Identificador unico de la relacion con el estatus de la observacion.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_estatus_observacion")
	private EstatusObservacion estatusObservacion;
	
	/**
	 * Usuario quien Rechaza o Aprueba la observacion.
	 */
	@ManyToOne
	@JoinColumn(name = "usuario_rechaza_aprueba")
	private User usuarioApruebaRechaza;
	
	/**
	 * Fecha aprueba o rechaza la observacion.
	 */
	@Column(name = "fecha_aprueba_rechaza")
	private Date fechaApruebaRechaza;
	
    @Override
    public Object clone() {
    	AnuenciaObservacion observ = null;
    	try {
    		observ = (AnuenciaObservacion) super.clone();
    	}
    	catch(CloneNotSupportedException e) {
    		return new AnuenciaObservacion();
    	}
        return observ;	
    }
    

}
