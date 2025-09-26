package mx.gob.tabasco.sa.anuencia.data.bean;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Firmas {
	private String codigo;
	private String hash;
	private String selloDigital;
	private String uuidSello;
}
