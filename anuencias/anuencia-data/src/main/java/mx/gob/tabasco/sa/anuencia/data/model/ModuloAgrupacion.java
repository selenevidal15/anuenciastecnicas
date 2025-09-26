package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter	
@Table(name = "modulo_agrupacion")
public class ModuloAgrupacion {
	  /**
     * Identificador unico de la agrupacion
     */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
    @SequenceGenerator(name = "seqGen", sequenceName = "moduloagrupacion_id_seq", allocationSize = 1)
    private Long id;

    /**
     * Codigo de la agrupacion
     */
    @Column(nullable = false, updatable = false)
    private String codigo;

    /**
     * Descripcion de la agrupacion
     */
    @Column(nullable = false)
    private String descripcion;

    /**
     * Formato en la cual se imprimira la agrupacion
     */
    @Column(nullable = false)
    private String formatoSalida;

    /**
     * Bandera que determina si esta habilitado la agrupacion
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

    /**
     * Numero entero que indica el orden en el cual debe ser mostrado el elemento
     */
    @Column(nullable = false)
    private Integer orden;
    
    /**
     * Fecha de Registro
     */
    @Column(nullable = false, updatable = false)
    private Date fecharegistro;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "moduloAgrupacion")
    @JsonManagedReference("moduloAgrupacionModulos")
    private Set<Modulo> modulos;
}
