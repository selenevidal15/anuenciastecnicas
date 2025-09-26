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
@Table(name = "cat_colores")
public class CatalogoColores {
	/**
     * Identificador unico del catalogo de colores
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_colores_cve_seq", allocationSize = 1)
	@Column(name = "cve_cat_color")
	private Long id;
	
	/**
     * Nombre del color.
     */
    @Column(name = "nombre_color", nullable = false)
    private String nombre;
	
	/*
	 * Código del color
	 */
	@Column(name = "codigo_color", nullable = false)
	private String color;
	
	/**
	 * Indica si esta activo el color.
	 */
    @Column(name = "activo_color", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
    /*
	 * Orden del color
	 */
	@Column(name = "orden_color")
	private Integer orden;

}
