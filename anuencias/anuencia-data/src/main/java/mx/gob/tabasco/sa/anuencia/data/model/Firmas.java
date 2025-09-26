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
@Table(name = "firmas")
public class Firmas {
	/**
     * Identificador unico del periodo de administracion
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "firmas_cve_seq", allocationSize = 1)
	@Column(name = "cve_firmas")
	private Long id;
	
	/**
	 * Identificador de la relacion con el catalogo tipo de firma.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_cat_tipo_firma", nullable = false)
	private CatalogoTipoFirma tipoFirma;
	
	/**
	 * Identificador de la relacion con el usuario firma.
	 */
	@ManyToOne
	@JoinColumn(name = "cve_usuario_firma", nullable = false)
	private User usuarioFirma;
	
	/**
     * Bandera booleana que indica si la firma esta activa
     */
    @Column(name= "activo_firma", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;
    
    /**
     * Fecha de registro de la firma.
     */
    @Column(name = "fecha_registro_firma", nullable = false)
    private Date fechaRegistro;
}
