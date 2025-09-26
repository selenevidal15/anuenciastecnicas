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
@Table(name = "subcategoria_unidad_medida")
public class SubCategoriaUnidadMedida {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "subcategoria_unidad_medida_cve_seq", allocationSize = 1)
	@Column(name = "cve_subcategoria_unidad")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="cve_subcategoria")
	private CatalogoSubCategorias subcategoria;
	
	@ManyToOne
	@JoinColumn(name = "cve_unidad_medida")
	private CatalogoUnidadMedida unidaMedida;
	
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
}
