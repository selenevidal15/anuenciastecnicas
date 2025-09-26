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
@Table(name = "tipo_entidad")
public class TipoEntidad {
	/**
	 * Identificador unico del tipo entidad
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "tipo_entidad_cve_seq", allocationSize = 1)
	@Column(name = "cve_tipo_entidad")
	private Long id;
	
	/**
	 * Nombre de la descripcion.
	 */
	@Column(name = "desc_tipo_entidad", nullable = false)
	private String descripcionTipoEntidad;

}
