package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "estatus_anuencia")
public class EstatusAnuencia implements Cloneable {
	public static final String EN_CAPTURA = "REGISTROINTERNO";
	public static final String ENVIADA = "ENVIADA";
	public static final String RECIBIDA = "RECIBIDA";
	public static final String EN_VALIDACION = "ENVALIDACION";
	public static final String CALIFICADA = "CALIFICADA";
	public static final String VALIDADA_FIRMA= "VALIDADAPARAFIRMA";
	public static final String FIRMA_DICTAMEN = "FIRMADICTAMEN"; 
	public static final String FIRMA_OFICIO = "FIRMAOFICIO";
	public static final String AUTORIZADA = "AUTORIZADA";
	public static final String RECHAZADA = "RECHAZADA";
	public static final String OBSERVACION_SOLVENTADA = "OBSERVACIONESSOLVENTADAS";
	public static final String CON_OBSERVACIONES = "CONOBSERVACIONES";
	public static final String CANCELADA = "CANCELADA";
	public static final String PRE_VALIDADA = "PRE_VALIDADA";
	public static final String FINALIZADA = "FINALIZADA";
	public static final String FINALIZADA_RECHAZADA = "FINALIZADA_RECHAZADA";

	/**
     * Identificador unico del estatus de la anuencia
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "estatus_anuencia_cve_seq", allocationSize = 1)
	@Column(name = "cve_estatus_anuencia")
	private Long id;
	
	/*
	 * descripci�n del estatus de la anuencia
	 */
	@Column(name = "desc_estatus_anuencia", nullable = false)
	private String descripcion; 
	
	/**
     * Codigo unico que identifica paera desc_estatus_anuencia.
     */
    @Column(name = "codigo_estatus_anuencia", nullable = false, unique = true, updatable = false)
    private String codigo;
	
	
	/**
     * Formato con el que se imprime el catalogo, puede contener tags HTML.
     */
    @Column(name = "formatosalida_estatus_anuencia", nullable = false)
    private String formatoSalida;

    /**
     * Bandera booleana que indica si el catalogo esta activo.
     */
    @Column(name = "activo_estatus_anuencia", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;


    @Override
    public Object clone() {
        try {
            return (EstatusAnuencia) super.clone();
        } catch (CloneNotSupportedException e) {
            return new EstatusAnuencia();
        }
    }
}
