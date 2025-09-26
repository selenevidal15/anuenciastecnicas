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

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "anuencia_con_copia")
public class AnuenciaConCopia implements Cloneable{
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqGen")
	@SequenceGenerator(name = "seqGen", sequenceName = "anuencia_con_copia_cve_seq", allocationSize = 1)
	@Column(name = "cve_anuencia_con_copia")
	private Long id;
	
	@Column(name="titulo_usuario_con_copia")
	private String titulo;
	
	@Column(name="nombre_usuario_con_copia")
	private String nombre;
    
	@Column(name="cargo_usuario_con_copia")
	private String cargo;
    
	@ManyToOne
	@JoinColumn(name = "cve_anuencia")
	private Anuencia anuencia;
    
    private Integer orden;
    
    @Override
    public Object clone() {
    	AnuenciaConCopia ccp = null;
        try {
        	ccp = (AnuenciaConCopia) super.clone();
        	
        } catch (CloneNotSupportedException e) {
            return new AnuenciaConCopia();
        }
        
        return ccp;
    }
}
