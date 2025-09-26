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

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "subcategoria_documento")
public class SubCategoriaDocumento implements Cloneable {

	public static final String ENTIDAD_SUBCATEGORIA_DOCUMENTO = "SUBCATEGORIA_DOCUMENTO";
	/**
	 * Identificador unico del RecursoDocumento.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "subcategoria_documento_cve_seq", allocationSize = 1)
	@Column(name = "cve_subcategoria_documento")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "cve_subcategoria_documento_requerido", nullable = false)
	private SubCategoriaDocumentoRequerido subCategoriaDocumentoRequerido;

	@ManyToOne
	@JoinColumn(name = "cve_anuencia_lote", nullable = false)
	@JsonBackReference("subCategoriaDocumentos")
	private AnuenciaLote anuenciaLote;

	@Column(name = "desc_documento", nullable = false)
	private String descripcion;

	@Column(name = "nombre_documento", nullable = false)
	private String nombre;

	@Column(name = "ruta_documento", nullable = false)
	private String ruta;
	
	@Column(name = "fecha_documento", nullable = false)
	private Date fecha;
	
	/**
	 * Identificador unico de la relacion con el proveedor.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_proveedor")
	private CatProveedores proveedor;
	
    /**
     * Indica si el sub categoria documento esta activo. ha sido borrado acepta valores como: True o False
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
    
    
	@Override
	public Object clone() {
	    try {
	        return (SubCategoriaDocumento) super.clone();
	    } catch (CloneNotSupportedException e) {
	        return new SubCategoriaDocumento();
	    }
	}
}
