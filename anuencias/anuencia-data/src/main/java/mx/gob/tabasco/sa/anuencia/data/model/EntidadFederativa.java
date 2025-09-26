package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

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
@Table(name= "entidadfederativa")
public class EntidadFederativa {
	/**
	 * Identificador unico del catalogo de Entidad Federativa.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "entidadfederativa_id_seq", allocationSize = 1)
	private Long id;
	
	/**
     * Codigo de la Entidad Federativa
     */
    @Column(nullable = false, updatable = false, unique = true)
    private String  codigo;
    
    /**
     * descripcion de la Entidad Federativa
     */
    @Column(nullable = false)
    private String  descripcion;
    

    /**
     * Indica si la Entidad Federativa esta activo. Los valores aceptados son: True o False
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
    /**
     * Fecha de registro la Entidad Federativa en base de datos
     */
    @Column(nullable = false, updatable = false)
    private Date    fechaRegistro;

}
