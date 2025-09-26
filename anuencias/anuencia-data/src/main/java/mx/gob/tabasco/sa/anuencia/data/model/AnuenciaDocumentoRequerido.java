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
@Table(name = "anuencia_documentos_requeridos")
public class AnuenciaDocumentoRequerido {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencia_documentos_requeridos_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia_documento_requerido")
	private Long id;
	
	/**
     * Relación unica con la entidad documento 
     */
	@ManyToOne
	@JoinColumn(name = "cve_documento", nullable = false)
	private Documento documento;
	
    /**
     * Indica si el usuario esta activo. Los valores aceptados son: True o False
     */
    @Column(name = "opcional", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean opcional;
    
    /**
     * Relación unica con la entidad tipo_anuencia
     */
	@ManyToOne
	@JoinColumn(name = "cve_tipo_anuencia", nullable = false)
	private TipoAnuencia tipoAnuencia;
	
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
	
}
