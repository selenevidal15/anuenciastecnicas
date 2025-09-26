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
@Table(name = "cat_unidad_medida")
public class CatalogoUnidadMedida {
	/**
     * Identificador unico del catalogo
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_unidad_medida_cve_seq", allocationSize = 1)
	@Column(name = "cve_unidad_medida")
	private Long id;
	
	/*
	 * Codigo de la unidad de medida
	 */
	@Column(name = "codigo_unidad_medida", nullable = false)
	private String codigo;
	
	/*
	 * descripción para el catalogo tipo de firma
	 */
	@Column(name = "desc_unidad_medida", nullable = false)
	private String descripcion;
	
	/**
	 * Indica si el lote esta activo. Los valores aceptados son: True o False
	 */
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	/**
	 * Codigo de la unidad de medida en Ebs 
	 * 
	 */
	  @Column(name="codigo_ebs")
	  private String codigoEbs;
	  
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
