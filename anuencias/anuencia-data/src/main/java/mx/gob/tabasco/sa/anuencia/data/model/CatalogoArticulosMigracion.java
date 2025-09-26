package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_articulos_migracion")
public class CatalogoArticulosMigracion {

	@Id
	@Column(name="codigo_articulo", nullable = false)
	private String codigoArticulo;
	
	@Column(name="nombre_articulo", nullable = false)
	private String nombreArticulo;
	
	@Column(name="organizacion") 
	private String organizacion; 
	
	@Column(name="cod_unidad_medida", nullable = false)
	private String codigoUnidad;
	
	@Column(name="codigo_partida")
	private String codigoPartida;
	
	@Column(name="cve_partida")
	private Long cvePartida;
	
	@Column(name="cve_unidad_medida")
	private Long cveUnidadMedida;
	
	@Column(name="mensaje")
	private String mensaje;
	
}
