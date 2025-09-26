package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cat_programa_presupuestal")
public class CatalogoPrograma {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_programa_presupuestal_cve_seq", allocationSize = 1)
	@Column(name= "cve_programa_presupuestal", nullable= false)
	private Long id;
	
	/**
	 * Codigo unico que identifica al catalogo.
	 */
	@Column(name="codigo_programa_presupuestal", nullable = false)
	private String codigo;
	
	/**
	 * Descripción detallada del catalogo.
	 */
	@Column(name="desc_programa_presupuestal", nullable = false)
	private String descripcion;
	
	@Column(name="nivel")
	private int nivel;
	
	@Column(name="activo", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	@Column(name="orden")
	private int orden;
	
	@Transient
	private String formatoSalida;
	
	public String getFormatoSalida() {
		String folio = "";
		 if(codigo != null && descripcion != "") {
			 folio = codigo + '-' + descripcion ;
			 
		 }else {
				return "";
		 }
	
		return folio;
	}
	
}
