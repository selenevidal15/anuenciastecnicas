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
@Table(name= "municipio")
public class Municipio {
	/**
	 * Identificador unico del catalogo de Municipio.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "municipio_id_seq", allocationSize = 1)
	private Long id;
	
	/**
     * Codigo del municipio
     */
    @Column(nullable = false, updatable = false, unique = true)
    private String  codigo;
    
    /**
     * descripcion del Municipio
     */
    @Column(nullable = false)
    private String  descripcion;
    

    /**
     * Indica si el Municipio esta activo. Los valores aceptados son: True o False
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
    /**
     * Fecha de registro del Municipio en base de datos
     */
    @Column(nullable = false, updatable = false)
    private Date    fechaRegistro;
    
    /**
     * Entidad Federativa en la que esta asignado el Municipio.
     */
    @ManyToOne
	@JoinColumn(name="identidadfederativa")
	private EntidadFederativa entidadFederativa;
}
