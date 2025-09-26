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
@Table(name = "cat_articulos")
public class CatalogoArticulos {

	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_articulos_cve_seq", allocationSize = 1)
	@Column(name= "cve_articulo", nullable= false)
	private Long id;
	
	@Column(name="codigo_articulo", nullable = false)
	private String codigoArticulo;
	
	@Column(name="nombre_articulo", nullable = false)
	private String nombreArticulo;
	
	@ManyToOne
	@JoinColumn(name = "cve_partida", nullable = true)
	private CatalogoPartidas partida;
	
	@ManyToOne
	@JoinColumn(name = "cve_unidad_medida", nullable = false)
	private CatalogoUnidadMedida unidadMedida;
	
	/**
	 * Indica si el lote esta activo. Los valores aceptados son: True o False
	 */
	@Column(nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	
	@Column(name="ebs_oracle")
	private String ebsOracle;

    @Column(name="cod_unidad_medida")
	private String codigoUnidadMedida;
	
	@Column(name="codigo_partida")
	private String codigoPartida;	
}
