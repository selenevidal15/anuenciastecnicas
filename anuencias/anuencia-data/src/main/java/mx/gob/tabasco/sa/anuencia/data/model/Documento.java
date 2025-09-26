package mx.gob.tabasco.sa.anuencia.data.model;

import java.util.Date;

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
@Table(name = "cat_documentos")
public class Documento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "cat_documentos_cve_cat_documento_seq", allocationSize = 1)
	@Column(name = "cve_documento")
	private Long id;

	@Column(name = "desc_documento", nullable = false)
	private String descripcion;

	@Column(name = "codigo_documento", nullable = false, updatable = false)
	private String codigo;

	@ManyToOne
	@JoinColumn(name = "cve_tipo_documento", nullable = false)
	private TipoDocumento tipo;

	@Column(name = "cve_estatus", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean activo;
	
	@Column(name = "requiere_proveedor", nullable = false)
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private Boolean requiereProveedor;
	
	/*
	 * Relación unica con el subtipo de documento
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="cve_subtipo_documento")
	private SubtipoDocumento subtipoDocumento;
	

}
