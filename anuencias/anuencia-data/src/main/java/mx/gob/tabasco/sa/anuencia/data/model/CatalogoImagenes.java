package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_imagenes")
public class CatalogoImagenes {
	/**
     * Identificador unico del catalogo de imagenes
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_imagenes_cve_seq", allocationSize = 1)
	@Column(name = "cve_imagen")
	private Long id;
	
	/**
     * Nombre de la imagen.
     */
    @Column(name = "nombre_imagen", nullable = false)
    private String nombre;
	
	/*
	 * Ruta de la imagen
	 */
	@Column(name = "ruta_imagen", nullable = false)
	private String ruta;
	
	/**
     * Descripcion de la imagen.
     */
    @Column(name = "descripcion_imagen", nullable = false)
    private String descripcion;

}
