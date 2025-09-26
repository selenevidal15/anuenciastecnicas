package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;
import java.util.Set;

import javax.persistence.*;

import org.hibernate.annotations.Type;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Modulo {

    /**
     * Identificador unico del catalogo
     */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
    @SequenceGenerator(name="seqGen", sequenceName = "modulo_id_seq", allocationSize = 1)
    private Long id;

    /**
     * Codigo unico que identifica al catalogo.
     */
    @Column(nullable = false, unique = true, updatable = false)
    private String codigo;

    /**
     * Descripción detallada del catalogo.
     */
    private String descripcion;

    /**
     * Formato con el que se imprime el catalogo, puede contener tags HTML.
     */
    @Column(nullable = false)
    private String formatoSalida;

    /**
     * Bandera booleana que indica si el catalogo esta activo.
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

    /**
     * Fecha de registro del catalogo.
     */
    @Column(nullable = false, updatable = false)
    private Date fechaRegistro;

    @Column(nullable = false)
    private String url;

    @Column
    private String logo;

    /**
     * Numero entero que indica el orden en el cual debe ser mostrado el elemento
     */
    @Column(nullable = false)
    private Integer orden;

    @ManyToOne
    @JoinColumn(name = "idmoduloagrupacion", nullable = false)
    @JsonBackReference("moduloAgrupacionModulos")
    private ModuloAgrupacion moduloAgrupacion;
    
    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinTable(name = "modulo_accion"
            , joinColumns = @JoinColumn(name = "idmodulo", nullable = false, updatable = false)
            , inverseJoinColumns = @JoinColumn(name = "idaccion", nullable = false, updatable = false))
    private Set<Accion> accion;
}
