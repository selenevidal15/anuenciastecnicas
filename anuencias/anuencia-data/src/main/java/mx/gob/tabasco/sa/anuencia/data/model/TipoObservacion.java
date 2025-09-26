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
@Table(name = "tipo_observacion")
public class TipoObservacion {
	public static final String TIPO_AGREGO_DOCUMENTO = "AGREGO_DOCUMENTO";
	public static final String TIPO_ELIMINO_DOCUMENTO = "ELIMINO_DOCUMENTO";
	public static final String TIPO_MODIFICO_DOCUMENTO = "MODIFICO_DOCUMENTO";
	public static final String TIPO_MODIFICO_DATO = "MODIFICO_DATO";
	
	/**
	 * Identificador unico de la entidad tipo de observacion.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tipo_observacion_cve_seq", allocationSize = 1)
	@Column(name = "cve_tipo_observacion")
	private Long id;
	
	
	/**
	 * Codigo del tipo de observacion.
	 */
	@Column(name = "codigo_tipo_observacion", nullable = false)
	private String codigo;
	
	/**
	 * Descripcion de tipo de observacion.
	 */
	@Column(name = "desc_tipo_observacion", nullable = false)
	private String descripcionTipo;
	
	/**
	 * Formato de salida de tipo de observacion.
	 */
	@Column(name = "formato_salida_tipo_observacion", nullable = false)
	private String formatoSalida;
	
	/**
	 * Indica si esta activo el tipo de observacion.
	 */
    @Column(name = "activo_tipo_observacion",nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
    /**
     * Indica si el objeto es editable o no.
     */
    @Column(name = "editable_tipo_observacion",nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean editable;
        
}
