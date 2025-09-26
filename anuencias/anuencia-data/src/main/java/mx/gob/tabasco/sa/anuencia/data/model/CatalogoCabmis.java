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
import javax.persistence.Transient;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_cabmis")
public class CatalogoCabmis {
	
	/**
	 * Identificador unico del catalogo
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_cabmis_cve_seq", allocationSize = 1)
	@Column(name= "cve_cabmi", nullable= false)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "cve_partida", nullable = true)
	private CatalogoPartidas partida;
	
	@Column(name="codigo_cabmi", nullable = false)
	private String codigoCabmi;
	
	@Column(name="nombre_cabmi", nullable = false)
	private String nombreCabmi;
	
	@Column(nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;

	@Transient
	private String formatoSalida;
	
	public String getFormatoSalida() {
		String folio = "";
		 if(codigoCabmi != null && nombreCabmi != "") {
			 folio = codigoCabmi + '-' + nombreCabmi ;
			 
		 }else {
				return "";
		 }
	
		return folio;
	}
	
}
