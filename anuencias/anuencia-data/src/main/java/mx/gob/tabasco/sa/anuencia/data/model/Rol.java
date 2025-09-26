package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.SequenceGenerator;

import org.hibernate.annotations.Type;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Rol {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "rol_id_seq", allocationSize = 1)
	private Long id;

	@Column(nullable = false, unique = true)
	private String codigo;

	@Column(nullable = false)
	private String descripcion;

	@Column(nullable = false)
	private String formatosalida;

	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;

	@Column(nullable = false, updatable = false)
	private Date fecharegistro;

	@ManyToMany(fetch = FetchType.LAZY, mappedBy = "rol")
	@JsonIgnore
	private Set<User> usuarios;
}
