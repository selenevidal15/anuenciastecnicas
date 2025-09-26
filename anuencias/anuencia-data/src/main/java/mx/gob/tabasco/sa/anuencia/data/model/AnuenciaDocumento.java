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

/**
 * Entidad Anuencia_Documentos
 * @author cmaig
 */
@Entity
@Getter
@Setter
@Table(name= "anuencia_documentos")
public class AnuenciaDocumento {
	public static final String ANUENCIA_DOCUMENTO = "ANUENCIA_DOCUMENTOS";
	
	/**
	 * Identificador unico de la anuencia documento.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencia_documentos_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia_documento")
	private Long id;
	
	/**
	 * Identificador unico de la relacion con la anuencia
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia", nullable = false, updatable = false)
	private Anuencia anuencia;
	
	/**
	 * Nombre del archivo o documento.
	 */
	@Column(name = "nombre_documento", nullable = false)
	private String nombreDocumento;
	
	/**
	 * Descripcion del archivo o documento.
	 */
	@Column(name = "desc_documento", nullable = false)
	private String descripcionDocumento;
	
	/**
	 * Fecha del archivo o documento.
	 */
	@Column(name = "fecha_documento", nullable = false)
	private Date fechaDocumento;
	
	/**
	 * Ruta de acceso de alojamiento del archivo.
	 */
	@Column(name = "ruta_documento", nullable = false)
	private String rutaDocumento;
	
	/**
	 * Identificador unico de la relacion con el documento requerido.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_anuencia_documento_requerido", nullable = false, updatable = false)
	private AnuenciaDocumentoRequerido documentoRequerido;
	
	/**
	 * Identificador unico de la relacion con el proveedor.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_proveedor")
	private CatProveedores proveedor;
	
    /**
     * Indica si el documento esta activo. ha sido borrado acepta valores como: True o False
     */
    @Column(nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean borrado;
    
    /**
     * Hash del documento 
     **/
    @Column(name="hash_documento")
    private String hashDocumento;
    
    
    @Column(name="numero_certificado")
    private String numeroCertificado;
        
    @Column(name="sello_digital")
	private String selloDigital;
    
    @Column(name="numero_certificado_oficio")
	private String numeroCertificadoOficio;
    
    @Column(name="sello_digital_oficio")
	private String selloDigitalOficio;
    
}
