package mx.gob.tabasco.sa.anuencia.data.model;

//import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
//import javax.persistence.GeneratedValue;
//import javax.persistence.GenerationType;
import javax.persistence.Id;
//import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tipo_firmante")
public class CatalogoTipoFirma {
	
	@Id
	@Column(name = "cve_tipo_firmante", nullable = false)
	private Long id;
	
	@Column(name = "codigo_tipo_firmante", nullable = false)
	private String codigo;
	
	@Column(name = "desc_tipo_firmante", nullable = false)
	private String descripcion;
	
	@Column(name = "formatosalida_tipo_firmante", nullable = false)
	private String formatoSalida;
	
	@Column(name = "activo_tipo_firmante", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	
//	/**
//     * Identificador unico del catalogo tipo de firma
//     */
//	@Id 
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
//	@SequenceGenerator(name = "seqGen", sequenceName = "cat_tipo_firma_cve_seq", allocationSize = 1)
//	@Column(name = "cve_cat_tipo_firma")
//	private Long id;
//	
//	/*
//	 * Codigo del catalogo tipo firma
//	 */
//	@Column(name = "codigo_cat_tipo_firma", nullable = false)
//	private String codigo;
//	
//	/*
//	 * descripción para el catalogo tipo de firma
//	 */
//	@Column(name = "desc_cat_tipo_firma", nullable = false)
//	private String descripcion;
//	
//	/*
//	 * formato salida para el catalogo tipo de firma
//	 */
//	@Column(name = "formato_salida_cat_tipo_firma", nullable = false)
//	private String formatoSalida;
//	
//	/**
//     * Fecha de registro del catalogo tipo firma.
//     */
//    @Column(name = "fecha_registro", nullable = false)
//    private Date fechaRegistro;
	

}
