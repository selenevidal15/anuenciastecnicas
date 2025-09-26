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
@Table(name = "tipo_anuencia")
public class TipoAnuencia implements Cloneable {

	public static final String VISTOBUENO = "VISTOBUENO";
	public static final String DICTAMEN = "DICTAMEN";
	/**
     * Identificador unico para el tipo de la anuencia
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tipo_anuencia_cve_seq", allocationSize = 1)
	@Column(name = "cve_tipo_anuencia")
	private Long id;
	
	/*
	 * descripción del tipo de anuencia
	 */
	@Column(name = "desc_tipo_anuencia", nullable = false)
	private String descripcion; 
	
	/**
     * Codigo unico que identifica para tipo_anuencia.
     */
    @Column(name = "codigo_tipo_anuencia", nullable = false, unique = true, updatable = false)
    private String codigo;
    
	/**
     * Formato con el que se imprime el catalogo, puede contener tags HTML.
     */
    @Column(name = "formatosalida_tipo_anuencia", nullable = false)
    private String formatoSalida;

    /**
     * Bandera booleana que indica si el catalogo esta activo.
     */
    @Column(name = "activo_tipo_anuencia", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

    
    @Override
    public Object clone() {
        try {
            return (TipoAnuencia) super.clone();
        } catch (CloneNotSupportedException e) {
            return new TipoAnuencia();
        }
    }
	
}
