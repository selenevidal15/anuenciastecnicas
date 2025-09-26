package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "ejercicio")
public class Ejercicio {
	/**
	 * Identificador unico del ejercicio
	 */
	@Id
	@Column(name = "cve_ejercicio", nullable = false)
	private Long id;

	/**
	 * Descripción del ejercicio
	 */
	@Column(name = "desc_ejercicio", nullable = false)
	private String descripcion;

	/**
	 * Bandera booleana que controla la vigencia del ejercicio.
	 */
	@Column(nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;

}
