package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.*;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Accion {
	   /**
     * Identificador unico del permiso
     */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
    @SequenceGenerator(name = "seqGen", sequenceName = "accion_id_seq", allocationSize = 1)
    private Long id;

    /**
     * Codigo del permiso
     */
    @Column(nullable = false, updatable = false)
    private String codigo;

    /**
     * Descripcion del permiso
     */
    @Column(nullable = false)
    private String descripcion;

    /**
     * Formato en la cual se imprimira el permiso
     */
    @Column(nullable = false)
    private String formatoSalida;

    /**
     * Bandera que determina si esta habilitado el permiso
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

    /**
     * Fecha de Registro
     */
    @Column(nullable = false, updatable = false)
    private Date fecharegistro;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "accion")
    @JsonIgnore
    private Set<Modulo> modulos;
}
