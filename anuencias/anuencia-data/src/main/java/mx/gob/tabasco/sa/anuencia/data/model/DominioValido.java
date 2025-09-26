package mx.gob.tabasco.sa.anuencia.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "dominios_validos")
public class DominioValido {
	
	/**
     * Identificador unico del dominio
     */
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "dominios_validos_cve_dominio_seq", allocationSize = 1)
	@Column(name = "cve_dominio")
	private Long id;
	
	/**
     * Dominio.
     */
    @Column(name = "dominio", nullable = false)
    private String dominio;
    
    
	/**
	 * Indica si esta activo.
	 */
    @Column(name = "cve_estatus", nullable = false)
    @Type(type = "org.hibernate.type.NumericBooleanType")
    private Boolean activo;

}
