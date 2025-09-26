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
@Table(name = "partida_subcategoria")
public class PartidaSubCategoria {
	
	/**
	 * Identificador unico de partida_subu_categoria
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "partida_subcategoria_cve_seq", allocationSize = 1)
	@Column(name= "cve_partida_subcategoria", nullable= false)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="cve_partida", nullable = false)
	CatalogoPartidas partida;
	
	@ManyToOne
	@JoinColumn(name="cve_subcategoria", nullable = false)
	CatalogoSubCategorias subcategorias;
	
	@Column(nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
}
