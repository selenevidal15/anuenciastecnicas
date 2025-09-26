package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.MappedSuperclass;

import org.hibernate.annotations.Type;

import lombok.Data;

@MappedSuperclass
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public class Catalogo {

	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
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
}
