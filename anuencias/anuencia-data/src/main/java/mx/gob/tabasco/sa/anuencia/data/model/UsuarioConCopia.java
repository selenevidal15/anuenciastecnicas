package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "usuario_con_copia")
public class UsuarioConCopia {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "usuario_con_copia_cve_seq", allocationSize = 1)
	@Column(name = "cve_usuario_con_copia")
	private Long id;
	
	@Column(name="titulo_usuario_con_copia")
	private String titulo;
	
	@Column(name="nombre_usuario_con_copia")
	private String nombre;
    
	@Column(name="cargo_usuario_con_copia")
	private String cargo;
    
	@Column(name="activo_usuario_con_copia")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
    
	@ManyToOne
	@JoinColumn(name = "cve_usuario")
	private User usuario;
    
    private Integer orden;
}
